public class AIRequest {
    public String difficulty = "hard";

    public static AIRequest fromJson(String json) {
        AIRequest request = new AIRequest();
        if (json == null || json.trim().isEmpty()) {
            return request;
        }

        json = json.trim();
        if (json.startsWith("{")) json = json.substring(1);
        if (json.endsWith("}")) json = json.substring(0, json.length() - 1);

        String[] parts = json.split(",");
        for (String part : parts) {
            String[] keyValue = part.split(":", 2);
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().replace("\"", "");
                String value = keyValue[1].trim().replace("\"", "");

                if (key.equals("difficulty") && !value.isEmpty()) {
                    request.difficulty = value;
                }
            }
        }

        return request;
    }
}