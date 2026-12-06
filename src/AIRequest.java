public class AIRequest {
    public String difficulty;

    public static AIRequest fromJson(String json) {
        AIRequest request = new AIRequest();

        // Simple JSON parsing without external libraries
        json = json.trim();
        if (json.startsWith("{")) json = json.substring(1);
        if (json.endsWith("}")) json = json.substring(0, json.length() - 1);

        String[] parts = json.split(",");
        for (String part : parts) {
            part = part.trim();
            if (part.startsWith("\"")) part = part.replace("\"", "");

            String[] keyValue = part.split(":");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim();
                String value = keyValue[1].trim();

                if (key.equals("difficulty")) {
                    request.difficulty = value.replace("\"", "");
                }
            }
        }

        return request;
    }
}