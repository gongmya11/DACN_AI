package vn.gearshop.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.gearshop.backend.dto.request.ChatbotRequest;
import vn.gearshop.backend.dto.response.ChatbotResponse;
import vn.gearshop.backend.dto.response.ProductResponse;
import vn.gearshop.backend.entity.Category;
import vn.gearshop.backend.entity.DiscountType;
import vn.gearshop.backend.entity.Product;
import vn.gearshop.backend.entity.Voucher;
import vn.gearshop.backend.repository.CategoryRepository;
import vn.gearshop.backend.repository.ProductRepository;
import vn.gearshop.backend.repository.VoucherRepository;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ChatbotService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private VoucherRepository voucherRepository;

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("###,###,###₫");

    public ChatbotResponse processMessage(ChatbotRequest request) {
        String originalMessage = (request != null && request.getMessage() != null)
                ? request.getMessage().trim()
                : "";

        if (originalMessage.isEmpty()) {
            return ChatbotResponse.builder()
                    .reply("Xin chào! Mình là GEARBOT 🤖. Bạn cần tìm kiếm sản phẩm gaming hoặc hỗ trợ thông tin gì ạ?")
                    .intent("EMPTY")
                    .quickReplies(getDefaultQuickReplies())
                    .build();
        }

        String normalized = removeAccents(originalMessage.toLowerCase());

        // 1. Kiểm tra intent: Mã giảm giá / Voucher
        if (containsAny(normalized, "voucher", "ma giam", "ma khuyen mai", "khuyen mai", "uu dai", "discount", "giam gia", "giam", "sale")) {
            return handleVoucherQuery();
        }

        // 2. Kiểm tra intent: Chính sách bảo hành & đổi trả
        if (containsAny(normalized, "bao hanh", "doi tra", "doi moi", "tra hang", "hoan tien", "loi san pham", "bao tri")) {
            return handleWarrantyQuery();
        }

        // 3. Kiểm tra intent: Giao hàng & vận chuyển
        if (containsAny(normalized, "giao hang", "ship", "van chuyen", "phi ship", "bao lau", "hoa toc", "nhan hang", "van don")) {
            return handleShippingQuery();
        }

        // 4. Kiểm tra intent: Phương thức thanh toán
        if (containsAny(normalized, "thanh toan", "chuyen khoan", "cod", "tien mat", "ngan hang", "tra gop", "vietqr", "techcombank")) {
            return handlePaymentQuery();
        }

        // 5. Kiểm tra intent: Liên hệ / Địa chỉ showroom
        if (containsAny(normalized, "dia chi", "o dau", "showroom", "cua hang", "lien he", "hotline", "sdt", "so dien thoai", "chi nhanh")) {
            return handleContactQuery();
        }

        // 6. Kiểm tra intent: Chào hỏi đơn thuần (nếu câu ngắn)
        if (isGreeting(normalized, originalMessage)) {
            return handleGreeting();
        }

        // 7. Intent chính: TÌM KIẾM VÀ TƯ VẤN SẢN PHẨM
        return handleProductSearch(originalMessage, normalized);
    }

    private ChatbotResponse handleVoucherQuery() {
        List<Voucher> vouchers = voucherRepository.findAll();
        LocalDateTime now = LocalDateTime.now();

        List<Voucher> activeVouchers = vouchers.stream()
                .filter(Voucher::isActive)
                .filter(v -> v.getExpirationDate() == null || v.getExpirationDate().isAfter(now))
                .collect(Collectors.toList());

        StringBuilder sb = new StringBuilder();
        sb.append("🎟️ **DANH SÁCH MÃ GIẢM GIÁ ĐANG ÁP DỤNG:**\n\n");

        if (activeVouchers.isEmpty()) {
            sb.append("Hiện tại các chương trình voucher đang được cập nhật thêm. Bạn có thể sử dụng các ưu đãi giảm giá trực tiếp có sẵn trên từng sản phẩm nhé!\n");
        } else {
            for (Voucher v : activeVouchers) {
                String discountText = (v.getDiscountType() == DiscountType.PERCENTAGE)
                        ? (v.getDiscountValue().stripTrailingZeros().toPlainString() + "%")
                        : (CURRENCY_FORMAT.format(v.getDiscountValue()));

                sb.append("• **").append(v.getCode()).append("** : Giảm **").append(discountText).append("**");
                if (v.getMinOrderValue() != null && v.getMinOrderValue().compareTo(BigDecimal.ZERO) > 0) {
                    sb.append(" (Đơn tối thiểu ").append(CURRENCY_FORMAT.format(v.getMinOrderValue())).append(")");
                }
                sb.append("\n");
            }
            sb.append("\n👉 *Bạn nhập mã này tại bước Thanh toán đơn hàng để được giảm giá nhé!*");
        }

        return ChatbotResponse.builder()
                .reply(sb.toString())
                .intent("VOUCHER")
                .quickReplies(Arrays.asList("Tìm chuột Gaming", "Bàn phím cơ", "Ghế Gaming", "Chính sách giao hàng"))
                .build();
    }

    private ChatbotResponse handleWarrantyQuery() {
        String reply = "🛡️ **CHÍNH SÁCH BẢO HÀNH & ĐỔI TRẢ GEARSHOP:**\n\n"
                + "• **Hàng chính hãng 100%:** Bảo hành chính hãng từ **12 - 24 tháng** theo tiêu chuẩn nhà sản xuất.\n"
                + "• **Đổi mới 1 - 1 trong 7 ngày đầu:** Áp dụng nếu sản phẩm phát sinh lỗi phần cứng từ nhà sản xuất.\n"
                + "• **Quy trình nhanh gọn:** Khách hàng chỉ cần mang sản phẩm hoặc gửi chuyển phát kèm mã đơn hàng.\n"
                + "• **Hỗ trợ trọn đời:** Vệ sinh linh kiện, hỗ trợ cài đặt driver & phần mềm gaming miễn phí.";

        return ChatbotResponse.builder()
                .reply(reply)
                .intent("POLICY_WARRANTY")
                .quickReplies(Arrays.asList("Chính sách giao hàng", "Phương thức thanh toán", "Chuột Logitech", "Bàn phím Gaming"))
                .build();
    }

    private ChatbotResponse handleShippingQuery() {
        String reply = "🚚 **CHÍNH SÁCH GIAO HÀNG & PHÍ SHIP:**\n\n"
                + "• **Nội thành TP.HCM:** Hỗ trợ giao hỏa tốc trong 2 giờ hoặc trong ngày.\n"
                + "• **Giao hàng toàn quốc:** Nhận hàng sau 2 - 4 ngày làm việc qua GHN/Viettel Post.\n"
                + "• **Ưu đãi FREESHIP:** Miễn phí vận chuyển cho đơn hàng từ **1.000.000₫** trở lên!\n"
                + "• Được phép **đồng kiểm sản phẩm** trước khi thanh toán.";

        return ChatbotResponse.builder()
                .reply(reply)
                .intent("POLICY_SHIPPING")
                .quickReplies(Arrays.asList("Phương thức thanh toán", "Mã giảm giá hôm nay", "Tìm chuột giá rẻ", "Bàn phím cơ"))
                .build();
    }

    private ChatbotResponse handlePaymentQuery() {
        String reply = "💳 **PHƯƠNG THỨC THANH TOÁN TIỆN LỢI:**\n\n"
                + "1. **COD (Thanh toán khi nhận hàng):** Kiểm tra hàng rồi thanh toán tiền mặt cho shipper.\n"
                + "2. **Chuyển khoản VietQR:** Quét mã QR Techcombank tích hợp sẵn trên web, xác nhận tự động 24/7.\n"
                + "3. Cam kết an toàn và bảo mật tuyệt đối cho mọi giao dịch!";

        return ChatbotResponse.builder()
                .reply(reply)
                .intent("POLICY_PAYMENT")
                .quickReplies(Arrays.asList("Mã giảm giá", "Chính sách bảo hành", "Xem ghế gaming", "Bàn nâng hạ"))
                .build();
    }

    private ChatbotResponse handleContactQuery() {
        String reply = "📍 **THÔNG TIN LIÊN HỆ & SHOWROOM GEARSHOP:**\n\n"
                + "• **Showroom:** Khu phố gaming, TP. Hồ Chí Minh\n"
                + "• **Hotline tư vấn:** 0123 456 789 (8:30 - 21:30 hàng ngày)\n"
                + "• **Email hỗ trợ:** gearshop@gmail.com\n"
                + "• Bạn có thể đặt mua trực tiếp ngay trên website với đầy đủ ưu đãi!";

        return ChatbotResponse.builder()
                .reply(reply)
                .intent("CONTACT")
                .quickReplies(Arrays.asList("Tìm chuột gaming", "Bàn phím cơ", "Ghế công thái học", "Voucher"))
                .build();
    }

    private boolean isGreeting(String normalized, String original) {
        if (original.length() > 30) return false;
        return normalized.matches("^(chao|xin chao|hello|hi|helo|alo|bot oi|shop oi|ad oi|co ai khong).*");
    }

    private ChatbotResponse handleGreeting() {
        String reply = "Chào bạn! Mình là **GEARBOT** 🤖 - Trợ lý ảo tư vấn thiết bị gaming tại GEARSHOP.\n\n"
                + "Mình có thể hỗ trợ bạn:\n"
                + "• Tìm kiếm chuột, bàn phím, ghế, bàn gaming đúng nhu cầu & túi tiền.\n"
                + "• Gợi ý các sản phẩm cùng loại bán chạy nhất.\n"
                + "• Tra cứu mã giảm giá & chính sách bảo hành, giao hàng.\n\n"
                + "Bạn đang muốn tìm sản phẩm gì hôm nay?";

        return ChatbotResponse.builder()
                .reply(reply)
                .intent("GREETING")
                .quickReplies(getDefaultQuickReplies())
                .build();
    }

    private ChatbotResponse handleProductSearch(String originalMessage, String normalized) {
        List<Product> allProducts = productRepository.findAll();

        if (allProducts.isEmpty()) {
            return ChatbotResponse.builder()
                    .reply("Dạ hiện tại kho hàng đang cập nhật thêm sản phẩm mới. Bạn vui lòng quay lại sau ít phút nhé!")
                    .intent("NO_DATA")
                    .quickReplies(getDefaultQuickReplies())
                    .build();
        }

        // Trích xuất điều kiện giá
        PriceFilter priceFilter = extractPriceFilter(normalized);

        // Trích xuất loại danh mục quan tâm
        String targetCategory = extractCategoryIntent(normalized);

        // Trích xuất thương hiệu quan tâm
        String targetBrand = extractBrandIntent(normalized);

        // Trích xuất đặc tính
        boolean wantCheap = containsAny(normalized, "re nhat", "re", "gia re", "ngon bo re", "re nhat");
        boolean wantExpensive = containsAny(normalized, "dat nhat", "cao cap", "xin nhat", "dat", "vip");
        boolean wantMechanical = containsAny(normalized, "co", "mechanical", "switch");
        boolean wantErgonomic = containsAny(normalized, "cong thai hoc", "ergonomic", "do dau lung");

        // Chấm điểm từng sản phẩm
        Map<Product, Integer> scoreMap = new HashMap<>();

        for (Product p : allProducts) {
            int score = 0;
            String pNameNorm = removeAccents((p.getName() != null ? p.getName() : "").toLowerCase());
            String pDescNorm = removeAccents((p.getDescription() != null ? p.getDescription() : "").toLowerCase());
            String pCatNorm = (p.getCategory() != null && p.getCategory().getName() != null)
                    ? removeAccents(p.getCategory().getName().toLowerCase())
                    : "";

            // 1. Kiểm tra bộ lọc giá trần
            if (priceFilter.maxPrice != null && p.getPrice() != null) {
                if (p.getPrice().compareTo(priceFilter.maxPrice) > 0) {
                    // Vượt giá tối đa -> bỏ qua hoặc trừ rất nặng
                    continue;
                }
            }
            if (priceFilter.minPrice != null && p.getPrice() != null) {
                if (p.getPrice().compareTo(priceFilter.minPrice) < 0) {
                    continue;
                }
            }

            // 2. Điểm khớp Danh mục
            if (!targetCategory.isEmpty()) {
                if (pCatNorm.contains(targetCategory) || pNameNorm.contains(targetCategory)) {
                    score += 50;
                }
            }

            // 3. Điểm khớp Thương hiệu
            if (!targetBrand.isEmpty()) {
                if (pNameNorm.contains(targetBrand) || pCatNorm.contains(targetBrand)) {
                    score += 40;
                }
            }

            // 4. Điểm khớp Đặc tính
            if (wantMechanical && (pNameNorm.contains("co") || pDescNorm.contains("co"))) {
                score += 30;
            }
            if (wantErgonomic && (pNameNorm.contains("cong thai hoc") || pDescNorm.contains("cong thai hoc"))) {
                score += 30;
            }

            // 5. Điểm khớp từ khóa người dùng
            String[] tokens = normalized.split("\\s+");
            for (String token : tokens) {
                if (token.length() <= 1) continue;
                if (pNameNorm.contains(token)) {
                    score += 15;
                } else if (pDescNorm.contains(token) || pCatNorm.contains(token)) {
                    score += 8;
                }
            }

            if (score > 0) {
                scoreMap.put(p, score);
            }
        }

        List<Product> matchedList = new ArrayList<>(scoreMap.keySet());

        // Sắp xếp
        if (wantCheap) {
            matchedList.sort(Comparator.comparing(Product::getPrice));
        } else if (wantExpensive) {
            matchedList.sort(Comparator.comparing(Product::getPrice).reversed());
        } else {
            matchedList.sort((p1, p2) -> scoreMap.get(p2).compareTo(scoreMap.get(p1)));
        }

        // Nếu không khớp từ khóa nào nhưng có bộ lọc giá
        if (matchedList.isEmpty() && (priceFilter.maxPrice != null || priceFilter.minPrice != null)) {
            matchedList = allProducts.stream()
                    .filter(p -> priceFilter.maxPrice == null || p.getPrice().compareTo(priceFilter.maxPrice) <= 0)
                    .filter(p -> priceFilter.minPrice == null || p.getPrice().compareTo(priceFilter.minPrice) >= 0)
                    .sorted(Comparator.comparing(Product::getPrice))
                    .collect(Collectors.toList());
        }

        // Lấy top matched sản phẩm (tối đa 4 sản phẩm chính)
        List<Product> mainProducts = matchedList.stream().limit(4).collect(Collectors.toList());

        // Tìm các sản phẩm GỢI Ý CÙNG LOẠI (Suggested Similar Products)
        List<Product> suggestedProducts = findSimilarProducts(mainProducts, allProducts, targetCategory);

        List<ProductResponse> mainResponses = mainProducts.stream()
                .map(ProductResponse::fromProduct)
                .collect(Collectors.toList());

        List<ProductResponse> suggestedResponses = suggestedProducts.stream()
                .map(ProductResponse::fromProduct)
                .collect(Collectors.toList());

        // Xây dựng câu trả lời đúng trọng tâm
        String replyText = buildFocusedReply(originalMessage, mainProducts, suggestedProducts, priceFilter, targetCategory, targetBrand);

        List<String> dynamicQuickReplies = buildQuickReplies(targetCategory, targetBrand);

        return ChatbotResponse.builder()
                .reply(replyText)
                .intent("SEARCH_PRODUCT")
                .products(mainResponses)
                .suggestedProducts(suggestedResponses)
                .quickReplies(dynamicQuickReplies)
                .build();
    }

    private List<Product> findSimilarProducts(List<Product> mainProducts, List<Product> allProducts, String targetCategory) {
        Set<Long> mainIds = mainProducts.stream().map(Product::getId).collect(Collectors.toSet());
        List<Product> similar = new ArrayList<>();

        // Ưu tiên 1: Cùng category với sản phẩm chính
        if (!mainProducts.isEmpty()) {
            Category mainCat = mainProducts.get(0).getCategory();
            if (mainCat != null) {
                for (Product p : allProducts) {
                    if (!mainIds.contains(p.getId()) && p.getCategory() != null && Objects.equals(p.getCategory().getId(), mainCat.getId())) {
                        similar.add(p);
                        if (similar.size() >= 3) break;
                    }
                }
            }
        }

        // Ưu tiên 2: Cùng category cha (parent category)
        if (similar.size() < 3 && !mainProducts.isEmpty()) {
            Category mainCat = mainProducts.get(0).getCategory();
            if (mainCat != null && mainCat.getParent() != null) {
                Long parentId = mainCat.getParent().getId();
                for (Product p : allProducts) {
                    if (!mainIds.contains(p.getId()) && !similar.contains(p)
                            && p.getCategory() != null && p.getCategory().getParent() != null
                            && Objects.equals(p.getCategory().getParent().getId(), parentId)) {
                        similar.add(p);
                        if (similar.size() >= 3) break;
                    }
                }
            }
        }

        // Ưu tiên 3: Sản phẩm ngẫu nhiên khác để phong phú gợi ý
        if (similar.size() < 3) {
            for (Product p : allProducts) {
                if (!mainIds.contains(p.getId()) && !similar.contains(p)) {
                    similar.add(p);
                    if (similar.size() >= 3) break;
                }
            }
        }

        return similar;
    }

    private String buildFocusedReply(
            String originalQuery,
            List<Product> mainProducts,
            List<Product> suggestedProducts,
            PriceFilter priceFilter,
            String targetCategory,
            String targetBrand
    ) {
        StringBuilder sb = new StringBuilder();

        if (mainProducts.isEmpty()) {
            sb.append("Dạ GEARSHOP chưa tìm thấy sản phẩm nào khớp hoàn toàn với yêu cầu: \"**")
                    .append(originalQuery).append("**\".\n\n")
                    .append("👉 Dưới đây là một số sản phẩm gaming hot nhất hiện có tại shop, bạn tham khảo nhé!");
            return sb.toString();
        }

        sb.append("Dạ GEARSHOP đã tìm thấy **").append(mainProducts.size()).append("** sản phẩm");

        if (!targetBrand.isEmpty()) {
            sb.append(" **").append(targetBrand.toUpperCase()).append("**");
        }
        if (!targetCategory.isEmpty()) {
            sb.append(" thuộc danh mục **").append(getCategoryDisplay(targetCategory)).append("**");
        }
        if (priceFilter.maxPrice != null) {
            sb.append(" với mức giá dưới **").append(CURRENCY_FORMAT.format(priceFilter.maxPrice)).append("**");
        }

        sb.append(" phù hợp nhất với câu hỏi của bạn:\n\n");

        for (int i = 0; i < mainProducts.size(); i++) {
            Product p = mainProducts.get(i);
            sb.append((i + 1)).append(". **").append(p.getName()).append("** - Giá: **")
                    .append(CURRENCY_FORMAT.format(p.getPrice())).append("**");
            if (p.getStockQuantity() != null && p.getStockQuantity() > 0) {
                sb.append(" *(Còn hàng)*");
            } else {
                sb.append(" *(Tạm hết)*");
            }
            sb.append("\n");
        }

        if (!suggestedProducts.isEmpty()) {
            sb.append("\n💡 **Gợi ý thêm:** Shop cũng đã chọn sẵn các sản phẩm cùng loại bên dưới để bạn dễ dàng so sánh cấu hình và mức giá nhé!");
        }

        return sb.toString();
    }

    private String getCategoryDisplay(String catIntent) {
        switch (catIntent) {
            case "chuot": return "Chuột Gaming";
            case "ban phim": return "Bàn phím cơ";
            case "ghe": return "Ghế công thái học & Gaming";
            case "ban": return "Bàn Gaming & Nâng hạ";
            case "tai nghe": return "Tai nghe Gaming";
            case "man hinh": return "Màn hình";
            default: return catIntent;
        }
    }

    private String extractCategoryIntent(String normalized) {
        if (containsAny(normalized, "chuot", "mouse")) return "chuot";
        if (containsAny(normalized, "ban phim", "phim", "keyboard")) return "ban phim";
        if (containsAny(normalized, "ghe", "chair")) return "ghe";
        if (containsAny(normalized, "ban", "desk", "nang ha", "chan chu k")) return "ban";
        if (containsAny(normalized, "tai nghe", "headset", "headphone")) return "tai nghe";
        if (containsAny(normalized, "man hinh", "monitor")) return "man hinh";
        return "";
    }

    private String extractBrandIntent(String normalized) {
        if (normalized.contains("logitech")) return "logitech";
        if (normalized.contains("asus")) return "asus";
        if (normalized.contains("razer")) return "razer";
        if (normalized.contains("corsair")) return "corsair";
        if (normalized.contains("dareu")) return "dareu";
        if (normalized.contains("edra") || normalized.contains("e-dra")) return "edra";
        if (normalized.contains("hyperx")) return "hyperx";
        return "";
    }

    private static class PriceFilter {
        BigDecimal minPrice = null;
        BigDecimal maxPrice = null;
    }

    private PriceFilter extractPriceFilter(String normalized) {
        PriceFilter filter = new PriceFilter();

        // Pattern dạng: duoi 1 trieu, duoi 500k, duoi 2tr, tam 1tr
        Pattern pUnder = Pattern.compile("(?:duoi|<|nho hon|tam|khoang|duoi khoang)\\s*([0-9]+(?:[\\.,][0-9]+)?)\\s*(trieu|tr|k|nghin|d|dong)?");
        Matcher mUnder = pUnder.matcher(normalized);
        if (mUnder.find()) {
            BigDecimal val = parseNumber(mUnder.group(1), mUnder.group(2));
            if (val != null) {
                filter.maxPrice = val;
            }
        }

        // Pattern dạng: tu X den Y trieu
        Pattern pRange = Pattern.compile("tu\\s*([0-9]+(?:[\\.,][0-9]+)?)\\s*(?:trieu|tr|k)?\\s*(?:den|-)\\s*([0-9]+(?:[\\.,][0-9]+)?)\\s*(trieu|tr|k)?");
        Matcher mRange = pRange.matcher(normalized);
        if (mRange.find()) {
            BigDecimal minVal = parseNumber(mRange.group(1), mRange.group(3) != null ? mRange.group(3) : "trieu");
            BigDecimal maxVal = parseNumber(mRange.group(2), mRange.group(3) != null ? mRange.group(3) : "trieu");
            if (minVal != null) filter.minPrice = minVal;
            if (maxVal != null) filter.maxPrice = maxVal;
        }

        return filter;
    }

    private BigDecimal parseNumber(String numStr, String unit) {
        try {
            double num = Double.parseDouble(numStr.replace(",", "."));
            if (unit == null) {
                if (num < 100) return BigDecimal.valueOf(num * 1_000_000L); // ví dụ "duoi 1" -> 1 triệu
                if (num <= 1000) return BigDecimal.valueOf(num * 1_000L); // ví dụ "duoi 500" -> 500k
                return BigDecimal.valueOf(num);
            }
            unit = unit.trim().toLowerCase();
            if (unit.startsWith("tr") || unit.contains("trieu")) {
                return BigDecimal.valueOf((long) (num * 1_000_000.0));
            } else if (unit.equals("k") || unit.contains("nghin")) {
                return BigDecimal.valueOf((long) (num * 1_000.0));
            }
            return BigDecimal.valueOf(num);
        } catch (Exception e) {
            return null;
        }
    }

    private List<String> buildQuickReplies(String category, String brand) {
        List<String> list = new ArrayList<>();
        if ("chuot".equals(category)) {
            list.add("Chuột Logitech G102");
            list.add("Chuột chơi game dưới 1 triệu");
            list.add("Bàn phím cơ đi kèm");
        } else if ("ban phim".equals(category)) {
            list.add("Bàn phím cơ giá rẻ");
            list.add("Bàn phím Gaming Asus");
            list.add("Chuột Logitech chơi game");
        } else if ("ghe".equals(category)) {
            list.add("Ghế công thái học");
            list.add("Ghế Gaming giá rẻ");
            list.add("Bàn nâng hạ");
        } else {
            list.add("🖱️ Chuột Logitech");
            list.add("⌨️ Bàn phím cơ");
            list.add("💺 Ghế công thái học");
            list.add("🎟️ Mã giảm giá hôm nay");
        }
        return list;
    }

    private List<String> getDefaultQuickReplies() {
        return Arrays.asList(
                "🖱️ Chuột Logitech giá tốt",
                "⌨️ Bàn phím cơ gaming",
                "💺 Ghế gaming & công thái học",
                "🎟️ Mã giảm giá hôm nay",
                "🚚 Chính sách bảo hành & ship"
        );
    }

    private boolean containsAny(String text, String... words) {
        for (String w : words) {
            if (text.contains(w)) return true;
        }
        return false;
    }

    private String removeAccents(String text) {
        if (text == null) return "";
        String nfd = Normalizer.normalize(text, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String result = pattern.matcher(nfd).replaceAll("");
        return result.replace("đ", "d").replace("Đ", "D");
    }
}
