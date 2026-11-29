package game;

import engine.render.Texture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** `npcs/<id>/portrait/<감정>_idle_N.png`, `<감정>_talk_N.png`. 없으면 normal, talk은 idle. */
public final class PortraitSet {

    private final Map<String, List<Texture>> clips = new HashMap<>();

    public PortraitSet(String id) {
        for (String emotion : new String[] {"normal", "happy", "surprised", "angry"}) {
            clips.put(emotion + "_idle", load(id, emotion + "_idle"));
            clips.put(emotion + "_talk", load(id, emotion + "_talk"));
        }
    }

    public Texture frame(String emotion, boolean talking, float time) {
        String emo = emotion == null || emotion.isBlank() ? "normal" : emotion;
        List<Texture> frames = clip(emo, talking);
        if (frames == null) {
            return null;
        }
        int index;
        if (!talking) {
            boolean blink = frames.size() > 1 && (time % 3.2f) > 3.08f;
            index = blink ? 1 : 0;
        } else {
            index = (int) (time * 8f) % frames.size();
        }
        return frames.get(index);
    }

    public void destroy() {
        for (List<Texture> frames : clips.values()) {
            for (Texture texture : frames) {
                texture.destroy();
            }
        }
    }

    private List<Texture> clip(String emotion, boolean talking) {
        List<Texture> frames = nonempty(emotion + (talking ? "_talk" : "_idle"));
        if (frames == null && talking) {
            frames = nonempty(emotion + "_idle");
        }
        if (frames == null) {
            frames = nonempty("normal_" + (talking ? "talk" : "idle"));
        }
        if (frames == null) {
            frames = nonempty("normal_idle");
        }
        return frames;
    }

    private List<Texture> nonempty(String key) {
        List<Texture> frames = clips.get(key);
        return frames == null || frames.isEmpty() ? null : frames;
    }

    private static List<Texture> load(String id, String name) {
        List<Texture> frames = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            String path = "/npcs/" + id + "/portrait/" + name + "_" + i + ".png";
            if (PortraitSet.class.getResource(path) == null) {
                break;
            }
            frames.add(Texture.loadResource(path));
        }
        return frames;
    }
}
