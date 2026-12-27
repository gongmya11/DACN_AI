/**
 * GEARSHOP CHATBOT CLIENT - GEARVN STYLE
 * Hỗ trợ tìm kiếm sản phẩm gaming, gợi ý sản phẩm cùng loại, phản hồi tức thì
 */

(function () {
    const STORAGE_KEY = 'gear_chatbot_history_v1';
    const BUBBLE_DISMISSED_KEY = 'gear_chatbot_bubble_dismissed';

    const ROBOT_ICON_SVG = `
        <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
            <rect x="4" y="6" width="16" height="12" rx="3" fill="#ffffff"/>
            <circle cx="8.5" cy="11.5" r="1.8" fill="#e94560"/>
            <circle cx="15.5" cy="11.5" r="1.8" fill="#e94560"/>
            <path d="M9 15C10 16 14 16 15 15" stroke="#e94560" stroke-width="1.6" stroke-linecap="round"/>
            <path d="M12 2V6" stroke="#ffffff" stroke-width="2" stroke-linecap="round"/>
            <circle cx="12" cy="2" r="1.5" fill="#fecdd3"/>
            <rect x="2" y="9" width="2" height="6" rx="1" fill="#ffffff"/>
            <rect x="20" y="9" width="2" height="6" rx="1" fill="#ffffff"/>
        </svg>
    `;

    const SEND_ICON_SVG = `
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <line x1="22" y1="2" x2="11" y2="13"></line>
            <polygon points="22 2 15 22 11 13 2 9 22 2"></polygon>
        </svg>
    `;

    const DEFAULT_CHIPS = [
        "🖱️ Chuột Logitech giá tốt",
        "⌨️ Bàn phím cơ gaming",
        "💺 Ghế gaming & công thái học",
        "🎟️ Mã giảm giá hôm nay",
        "🚚 Phí ship & bảo hành"
    ];

    let chatHistory = [];
    let isOpen = false;

    // Khởi tạo Chatbot Widget khi DOM sẵn sàng
    function init() {
        if (document.getElementById('gear-chatbot-root')) return;

        loadHistory();
        injectUI();
        bindEvents();

        // Hiển thị lời chào mặc định nếu chưa có lịch sử
        if (chatHistory.length === 0) {
            appendBotMessage(
                "Xin chào bạn! Mình là **GEARBOT** 🤖 - Trợ lý ảo tư vấn thiết bị gaming tại **GEARSHOP**.\n\n" +
                "Mình có thể hỗ trợ bạn tìm kiếm sản phẩm theo mức giá, thương hiệu, gợi ý phụ kiện cùng loại và giải đáp chính sách mua hàng.\n\n" +
                "Bạn cần tìm sản phẩm gì hôm nay?",
                [],
                [],
                DEFAULT_CHIPS,
                false
            );
        } else {
            renderHistory();
        }
    }

    function loadHistory() {
        try {
            const raw = sessionStorage.getItem(STORAGE_KEY);
            if (raw) chatHistory = JSON.parse(raw);
        } catch (e) {
            chatHistory = [];
        }
    }

    function saveHistory() {
        try {
            sessionStorage.setItem(STORAGE_KEY, JSON.stringify(chatHistory.slice(-25)));
        } catch (e) {}
    }

    function injectUI() {
        const root = document.createElement('div');
        root.id = 'gear-chatbot-root';

        const isBubbleDismissed = sessionStorage.getItem(BUBBLE_DISMISSED_KEY) === 'true';

        root.innerHTML = `
            <!-- Floating Launcher (Góc dưới bên phải) -->
            <div class="gear-chatbot-launcher-container" id="gear-chat-launcher">
                ${!isBubbleDismissed ? `
                    <div class="gear-chatbot-bubble" id="gear-chat-bubble" title="Bấm để chat với tư vấn viên">
                        <span>Bạn cần hỗ trợ gì?</span>
                        <span class="gear-chatbot-bubble-close" id="gear-chat-bubble-close" title="Đóng">&times;</span>
                    </div>
                ` : ''}

                <button class="gear-chatbot-btn" id="gear-chat-toggle-btn" aria-label="Mở khung chat hỗ trợ">
                    ${ROBOT_ICON_SVG}
                    <span class="gear-chatbot-badge"></span>
                </button>
            </div>

            <!-- Chat Window Popup -->
            <div class="gear-chatbot-window" id="gear-chat-window">
                <!-- Header -->
                <div class="gear-chat-header">
                    <div class="gear-chat-header-left">
                        <div class="gear-chat-avatar-wrapper">
                            ${ROBOT_ICON_SVG}
                            <span class="gear-chat-online-dot"></span>
                        </div>
                        <div class="gear-chat-title">
                            <h4>GEARBOT <span class="gear-badge-ai">AI 2.0</span></h4>
                            <p>Tư vấn gaming gear & hỗ trợ tìm kiếm</p>
                        </div>
                    </div>
                    <div class="gear-chat-header-actions">
                        <button class="gear-chat-header-btn" id="gear-chat-refresh-btn" title="Làm mới cuộc trò chuyện">&#x21bb;</button>
                        <button class="gear-chat-header-btn" id="gear-chat-close-btn" title="Thu nhỏ">&times;</button>
                    </div>
                </div>

                <!-- Chat Body (Messages) -->
                <div class="gear-chat-body" id="gear-chat-body"></div>

                <!-- Footer (Input) -->
                <div class="gear-chat-footer">
                    <form id="gear-chat-form" class="gear-chat-input-box" autocomplete="off">
                        <input type="text" id="gear-chat-input" class="gear-chat-input" 
                               placeholder="Hỏi về chuột, bàn phím, giá tiền, voucher..." maxlength="300" />
                        <button type="submit" class="gear-chat-send-btn" id="gear-chat-send-btn" aria-label="Gửi tin nhắn">
                            ${SEND_ICON_SVG}
                        </button>
                    </form>
                </div>
            </div>
        `;

        document.body.appendChild(root);
    }

    function bindEvents() {
        const toggleBtn = document.getElementById('gear-chat-toggle-btn');
        const bubble = document.getElementById('gear-chat-bubble');
        const bubbleClose = document.getElementById('gear-chat-bubble-close');
        const closeBtn = document.getElementById('gear-chat-close-btn');
        const refreshBtn = document.getElementById('gear-chat-refresh-btn');
        const form = document.getElementById('gear-chat-form');
        const input = document.getElementById('gear-chat-input');

        if (toggleBtn) toggleBtn.addEventListener('click', toggleChat);
        if (bubble) bubble.addEventListener('click', function (e) {
            if (e.target !== bubbleClose) openChat();
        });

        if (bubbleClose) {
            bubbleClose.addEventListener('click', function (e) {
                e.stopPropagation();
                if (bubble) bubble.remove();
                sessionStorage.setItem(BUBBLE_DISMISSED_KEY, 'true');
            });
        }

        if (closeBtn) closeBtn.addEventListener('click', closeChat);

        if (refreshBtn) {
            refreshBtn.addEventListener('click', function () {
                if (confirm("Bạn có muốn làm mới và xóa lịch sử cuộc trò chuyện này không?")) {
                    chatHistory = [];
                    sessionStorage.removeItem(STORAGE_KEY);
                    const body = document.getElementById('gear-chat-body');
                    if (body) body.innerHTML = '';
                    appendBotMessage(
                        "Đã làm mới cuộc trò chuyện! Bạn đang cần GEARBOT tìm kiếm phụ kiện gaming nào ạ?",
                        [],
                        [],
                        DEFAULT_CHIPS,
                        true
                    );
                }
            });
        }

        if (form) {
            form.addEventListener('submit', function (e) {
                e.preventDefault();
                const text = (input ? input.value : '').trim();
                if (!text) return;
                input.value = '';
                sendMessage(text);
            });
        }
    }

    function toggleChat() {
        if (isOpen) closeChat();
        else openChat();
    }

    function openChat() {
        isOpen = true;
        const win = document.getElementById('gear-chat-window');
        if (win) win.classList.add('open');
        const input = document.getElementById('gear-chat-input');
        if (input) setTimeout(() => input.focus(), 300);
        scrollToBottom();
    }

    function closeChat() {
        isOpen = false;
        const win = document.getElementById('gear-chat-window');
        if (win) win.classList.remove('open');
    }

    function scrollToBottom() {
        const body = document.getElementById('gear-chat-body');
        if (body) {
            setTimeout(() => {
                body.scrollTop = body.scrollHeight;
            }, 60);
        }
    }

    function renderHistory() {
        const body = document.getElementById('gear-chat-body');
        if (!body) return;
        body.innerHTML = '';

        chatHistory.forEach(item => {
            if (item.sender === 'user') {
                renderUserMessageElement(item.text);
            } else {
                renderBotMessageElement(item.text, item.products, item.suggestedProducts, item.chips);
            }
        });
        scrollToBottom();
    }

    function appendUserMessage(text) {
        chatHistory.push({ sender: 'user', text: text });
        saveHistory();
        renderUserMessageElement(text);
        scrollToBottom();
    }

    function renderUserMessageElement(text) {
        const body = document.getElementById('gear-chat-body');
        if (!body) return;

        const row = document.createElement('div');
        row.className = 'gear-msg-row user';
        row.innerHTML = `
            <div class="gear-msg-content">
                <div class="gear-msg-bubble">${escapeHtml(text)}</div>
            </div>
        `;
        body.appendChild(row);
    }

    function appendBotMessage(text, products = [], suggestedProducts = [], chips = [], doSave = true) {
        if (doSave) {
            chatHistory.push({
                sender: 'bot',
                text: text,
                products: products,
                suggestedProducts: suggestedProducts,
                chips: chips
            });
            saveHistory();
        }

        renderBotMessageElement(text, products, suggestedProducts, chips);
        scrollToBottom();
    }

    function renderBotMessageElement(text, products = [], suggestedProducts = [], chips = []) {
        const body = document.getElementById('gear-chat-body');
        if (!body) return;

        const row = document.createElement('div');
        row.className = 'gear-msg-row bot';

        let productsHtml = '';
        if (products && products.length > 0) {
            productsHtml = `
                <div class="gear-chat-products-wrap">
                    ${products.map(p => `
                        <div class="gear-chat-product-card">
                            <img src="${p.imageUrl || 'https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500&q=80'}" 
                                 alt="${escapeHtml(p.name)}" 
                                 class="gear-chat-p-img" 
                                 onerror="this.src='https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500&q=80'" />
                            <div class="gear-chat-p-info">
                                <div class="gear-chat-p-category">${escapeHtml(p.categoryName || 'Gaming Gear')}</div>
                                <div class="gear-chat-p-name" title="${escapeHtml(p.name)}">${escapeHtml(p.name)}</div>
                                <div class="gear-chat-p-price">${formatCurrency(p.price)}</div>
                                <div class="gear-chat-p-actions">
                                    <a href="/detail/${p.id}" class="gear-chat-btn-detail">🔍 Chi tiết</a>
                                    <button type="button" class="gear-chat-btn-addcart" data-id="${p.id}">🛒 Thêm giỏ</button>
                                </div>
                            </div>
                        </div>
                    `).join('')}
                </div>
            `;
        }

        let suggestedHtml = '';
        if (suggestedProducts && suggestedProducts.length > 0) {
            suggestedHtml = `
                <div class="gear-chat-similar-section">
                    <div class="gear-chat-similar-title">
                        <span>💡</span> Gợi ý cùng loại bạn có thể thích:
                    </div>
                    <div class="gear-chat-similar-list">
                        ${suggestedProducts.map(p => `
                            <div class="gear-chat-similar-item">
                                <div class="gear-chat-similar-left">
                                    <img src="${p.imageUrl || 'https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500&q=80'}" 
                                         alt="${escapeHtml(p.name)}" 
                                         class="gear-chat-similar-img"
                                         onerror="this.src='https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500&q=80'" />
                                    <a href="/detail/${p.id}" class="gear-chat-similar-name" title="${escapeHtml(p.name)}">${escapeHtml(p.name)}</a>
                                </div>
                                <span class="gear-chat-similar-price">${formatCurrency(p.price)}</span>
                            </div>
                        `).join('')}
                    </div>
                </div>
            `;
        }

        let chipsHtml = '';
        if (chips && chips.length > 0) {
            chipsHtml = `
                <div class="gear-chat-chips">
                    ${chips.map(chip => `
                        <button type="button" class="gear-chat-chip" data-chip="${escapeHtml(chip)}">${escapeHtml(chip)}</button>
                    `).join('')}
                </div>
            `;
        }

        row.innerHTML = `
            <div class="gear-msg-avatar">${ROBOT_ICON_SVG}</div>
            <div class="gear-msg-content" style="max-width: calc(100% - 42px);">
                <div class="gear-msg-bubble">${formatMarkdown(text)}</div>
                ${productsHtml}
                ${suggestedHtml}
                ${chipsHtml}
            </div>
        `;

        body.appendChild(row);

        // Bind quick click for chips
        row.querySelectorAll('.gear-chat-chip').forEach(btn => {
            btn.addEventListener('click', function () {
                const query = this.getAttribute('data-chip');
                sendMessage(query);
            });
        });

        // Bind quick add-to-cart
        row.querySelectorAll('.gear-chat-btn-addcart').forEach(btn => {
            btn.addEventListener('click', function () {
                const prodId = this.getAttribute('data-id');
                quickAddToCart(prodId, this);
            });
        });
    }

    function showTypingIndicator() {
        const body = document.getElementById('gear-chat-body');
        if (!body) return null;

        const row = document.createElement('div');
        row.className = 'gear-msg-row bot';
        row.id = 'gear-chat-typing-row';
        row.innerHTML = `
            <div class="gear-msg-avatar">${ROBOT_ICON_SVG}</div>
            <div class="gear-msg-content">
                <div class="gear-chat-typing">
                    <span></span>
                    <span></span>
                    <span></span>
                </div>
            </div>
        `;
        body.appendChild(row);
        scrollToBottom();
        return row;
    }

    function removeTypingIndicator() {
        const typing = document.getElementById('gear-chat-typing-row');
        if (typing) typing.remove();
    }

    async function sendMessage(queryText) {
        if (!queryText || !queryText.trim()) return;
        const text = queryText.trim();

        appendUserMessage(text);
        showTypingIndicator();

        const userId = (typeof getCurrentUserId === 'function') ? getCurrentUserId() : 1;

        try {
            const response = await fetch('/api/chatbot/message', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json; charset=utf-8'
                },
                body: JSON.stringify({
                    message: text,
                    userId: userId
                })
            });

            removeTypingIndicator();

            if (!response.ok) {
                throw new Error("Lỗi kết nối máy chủ (" + response.status + ")");
            }

            const data = await response.json();
            appendBotMessage(
                data.reply || "Dạ mình đã nhận thông tin, bạn có thể kiểm tra danh sách gợi ý dưới đây nha!",
                data.products || [],
                data.suggestedProducts || [],
                data.quickReplies || DEFAULT_CHIPS,
                true
            );
        } catch (err) {
            removeTypingIndicator();
            appendBotMessage(
                "⚠️ Dạ hiện tại kết nối đến hệ thống tư vấn đang bận. Bạn vui lòng thử lại hoặc chọn nhanh các gợi ý bên dưới nhé!",
                [],
                [],
                DEFAULT_CHIPS,
                true
            );
        }
    }

    async function quickAddToCart(productId, buttonElement) {
        if (!productId) return;
        const originalText = buttonElement.innerHTML;
        buttonElement.disabled = true;
        buttonElement.innerHTML = '⏳ Đang thêm...';

        const userId = (typeof getCurrentUserId === 'function') ? getCurrentUserId() : 1;

        try {
            const resp = await fetch('/api/cart/add', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json; charset=utf-8',
                    ...(typeof authHeaders === 'function' ? authHeaders() : {})
                },
                body: JSON.stringify({
                    userId: userId,
                    productId: Number(productId),
                    quantity: 1
                })
            });

            if (!resp.ok) {
                const errText = await resp.text();
                throw new Error(errText || "Không thể thêm sản phẩm");
            }

            buttonElement.innerHTML = '✅ Đã thêm!';
            buttonElement.style.background = '#10b981';

            if (typeof updateCartCount === 'function') {
                updateCartCount();
            }

            // Toast feedback
            if (typeof showToast === 'function') {
                showToast('🎉 Đã thêm sản phẩm vào giỏ hàng thành công!', 'success');
            }

            setTimeout(() => {
                buttonElement.disabled = false;
                buttonElement.innerHTML = originalText;
                buttonElement.style.background = '';
            }, 2000);
        } catch (e) {
            buttonElement.disabled = false;
            buttonElement.innerHTML = '❌ Lỗi';
            alert("Không thể thêm vào giỏ hàng: " + e.message);
            setTimeout(() => {
                buttonElement.innerHTML = originalText;
            }, 2000);
        }
    }

    function formatMarkdown(text) {
        if (!text) return '';
        let html = escapeHtml(text);
        // Bold: **text**
        html = html.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
        // Italic: *text*
        html = html.replace(/\*(.*?)\*/g, '<em>$1</em>');
        // Bullet points: • or -
        html = html.replace(/^([•\-])\s+(.+)$/gm, '<p style="margin: 3px 0 3px 12px;">• $2</p>');
        // Newlines to <br> if not in <p>
        html = html.replace(/\n\n/g, '<br><br>').replace(/\n/g, '<br>');
        return html;
    }

    function formatCurrency(val) {
        if (val == null) return '0₫';
        return Number(val).toLocaleString('vi-VN') + '₫';
    }

    function escapeHtml(str) {
        if (!str) return '';
        return String(str)
            .replace(/&/g, '&amp;')
            .replace(/</g, '&lt;')
            .replace(/>/g, '&gt;')
            .replace(/"/g, '&quot;')
            .replace(/'/g, '&#039;');
    }

    // Tự động load chatbot khi trang nạp xong
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', init);
    } else {
        init();
    }
})();
