public class MoveRequest {
    public int position = -1;
    public char player = ' ';

    public static MoveRequest fromJson(String json) {
        MoveRequest request = new MoveRequest();
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("Request body cannot be empty");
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

                if (key.equals("position")) {
                    request.position = Integer.parseInt(value);
                } else if (key.equals("player") && !value.isEmpty()) {
                    request.player = value.charAt(0);
                }
            }
        }

        return request;
    }
}