# NPC 그림 바꾸기

각 인물은 `src/main/resources/npcs/<id>/` 입니다. `id`는 `dialogue/npcs.json`의 키와 같습니다 (`mira`, `doyun`, `haneul`).

- `billboard.png` — 월드에 세우는 전신. 배경은 투명. 발은 그림 아래.
- `portrait/<감정>_idle_0.png`, `_1.png` — 대화 초상. `_1`은 눈 깜빡임.
- `portrait/<감정>_talk_0.png`, `_1.png` — 대사 타이핑 중에만. `_1`은 입 벌림.

감정은 `normal`, `happy`, `surprised`, `angry`. 대사 한 줄은 이렇게 고릅니다.

```json
{"text": "미라야.", "emotion": "surprised", "shake": true, "flash": true}
```

`talk`가 없으면 `idle`을, 감정이 없으면 `normal`을 씁니다. 파일을 넣고 `./gradlew run` 하면 됩니다.
