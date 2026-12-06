public class MoveRequest {
    public int position;
    public char player;

    public static MoveRequest fromJson(String json) {
        MoveRequest request = new MoveRequest();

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

                if (key.equals("position")) {
                    request.position = Integer.parseInt(value);
                } else if (key.equals("player")) {
                    request.player = value.replace("\"", "").charAt(0);
                }
            }
        }

        return request;
    }
}