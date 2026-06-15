import cv2
import mediapipe as mp
import pyautogui
import time

# Disable failsafe
pyautogui.FAILSAFE = False

# =========================
# MEDIAPIPE SETUP
# =========================

mp_hands = mp.solutions.hands
mp_draw = mp.solutions.drawing_utils

hands = mp_hands.Hands(
    max_num_hands=1,
    min_detection_confidence=0.75,
    min_tracking_confidence=0.75
)

# =========================
# CAMERA SETUP
# =========================

cap = cv2.VideoCapture(0)

cap.set(3, 640)
cap.set(4, 480)

# =========================
# COOLDOWN
# =========================

last_action_time = 0
cooldown = 1.2

# =========================
# MAIN LOOP
# =========================

while True:

    success, frame = cap.read()

    if not success:
        break

    # Flip camera
    frame = cv2.flip(frame, 1)

    h, w, c = frame.shape

    # RGB Conversion
    rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)

    # Hand Detection
    results = hands.process(rgb)

    gesture = "NO HAND"
    action = "NO ACTION"

    total_fingers = 0

    # =========================
    # HAND LANDMARKS
    # =========================

    if results.multi_hand_landmarks:

        for hand_landmarks in results.multi_hand_landmarks:

            # Draw hand landmarks
            mp_draw.draw_landmarks(
                frame,
                hand_landmarks,
                mp_hands.HAND_CONNECTIONS
            )

            landmarks = []

            # Store landmarks
            for id, lm in enumerate(hand_landmarks.landmark):

                cx = int(lm.x * w)
                cy = int(lm.y * h)

                landmarks.append((cx, cy))

            fingers = []

            # =========================
            # FINGER DETECTION
            # =========================

            # Thumb
            if landmarks[4][0] < landmarks[3][0]:
                fingers.append(1)
            else:
                fingers.append(0)

            # Index
            if landmarks[8][1] < landmarks[6][1]:
                fingers.append(1)
            else:
                fingers.append(0)

            # Middle
            if landmarks[12][1] < landmarks[10][1]:
                fingers.append(1)
            else:
                fingers.append(0)

            # Ring
            if landmarks[16][1] < landmarks[14][1]:
                fingers.append(1)
            else:
                fingers.append(0)

            # Pinky
            if landmarks[20][1] < landmarks[18][1]:
                fingers.append(1)
            else:
                fingers.append(0)

            # Count fingers
            total_fingers = fingers.count(1)

            # =========================
            # POINTER MODE
            # =========================

            if total_fingers == 1:

                index_x = landmarks[8][0]
                index_y = landmarks[8][1]

                screen_w, screen_h = pyautogui.size()

                mouse_x = int(screen_w / w * index_x)
                mouse_y = int(screen_h / h * index_y)

                pyautogui.moveTo(mouse_x, mouse_y)

                gesture = "1 FINGER"
                action = "POINTER"

            # =========================
            # GESTURE ACTIONS
            # =========================

            current_time = time.time()

            if current_time - last_action_time > cooldown:

                # CLOSED HAND
                if total_fingers == 0:

                    gesture = "FIST"
                    action = "FULL SCREEN"

                    pyautogui.press("f5")

                    last_action_time = current_time

                # 2 FINGERS
                elif total_fingers == 2:

                    gesture = "2 FINGERS"
                    action = "EXIT FULL SCREEN"

                    pyautogui.press("esc")

                    last_action_time = current_time

                # 3 FINGERS
                elif total_fingers == 3:

                    gesture = "3 FINGERS"
                    action = "PREVIOUS SLIDE"

                    pyautogui.press("left")

                    last_action_time = current_time

                # 5 FINGERS
                elif total_fingers == 5:

                    gesture = "OPEN PALM"
                    action = "NEXT SLIDE"

                    pyautogui.press("right")

                    last_action_time = current_time

            # =========================
            # SHOW FINGER COUNT
            # =========================

            cv2.putText(
                frame,
                f"Fingers: {total_fingers}",
                (20, 150),
                cv2.FONT_HERSHEY_SIMPLEX,
                1,
                (0, 255, 255),
                2
            )

    # =========================
    # DISPLAY TEXT
    # =========================

    cv2.putText(
        frame,
        f"Gesture: {gesture}",
        (20, 50),
        cv2.FONT_HERSHEY_SIMPLEX,
        1,
        (0, 255, 0),
        2
    )

    cv2.putText(
        frame,
        f"Action: {action}",
        (20, 100),
        cv2.FONT_HERSHEY_SIMPLEX,
        1,
        (255, 0, 0),
        2
    )

    # =========================
    # SHOW CAMERA
    # =========================

    cv2.imshow("AI Gesture Presentation Controller", frame)

    key = cv2.waitKey(1)

    # ESC TO EXIT
    if key == 27:
        break

# =========================
# RELEASE
# =========================

cap.release()
cv2.destroyAllWindows()