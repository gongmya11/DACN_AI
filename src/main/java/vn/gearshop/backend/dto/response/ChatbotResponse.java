package vn.gearshop.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotResponse {

    private String reply;
    private String intent;

    @Builder.Default
    private List<ProductResponse> products = new ArrayList<>();

    @Builder.Default
    private List<ProductResponse> suggestedProducts = new ArrayList<>();

    @Builder.Default
    private List<String> quickReplies = new ArrayList<>();
}
