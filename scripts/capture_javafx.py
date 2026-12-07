"""Capture uniquement la fenêtre JavaFX déjà lancée (PyAutoGUI 0.9.54)."""
from pathlib import Path
import time
import pyautogui

windows = [w for w in pyautogui.getWindowsWithTitle("ENSET - Design Patterns")
           if w.title == "ENSET - Design Patterns" and not w.isMinimized]
if len(windows) != 1:
    raise SystemExit(f"Fenêtre JavaFX unique attendue, trouvées : {len(windows)}")

window = windows[0]
window.activate()
time.sleep(0.5)
if window.width < 400 or window.height < 300:
    raise SystemExit("Dimensions de fenêtre inattendues")

output = Path(__file__).resolve().parents[1] / "docs" / "screenshots" / "22-javafx-pyautogui.png"
output.parent.mkdir(parents=True, exist_ok=True)
pyautogui.screenshot(region=(window.left, window.top, window.width, window.height)).save(output)
print(output)
