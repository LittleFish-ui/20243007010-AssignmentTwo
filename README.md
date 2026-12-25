# COMPX202/Y05853 Assignment Two — Whack-a-Mole

An Android implementation of the classic Whack-a-Mole arcade game, built to the specification and
UML diagrams supplied with the assignment.

## Game rules

* A 3x3 board of mole holes is shown and the player has **30 seconds** to score as many hits as
  possible.
* A mole pops out of a **random** hole roughly every 0.9 seconds and stays out for that long. Tapping
  a visible mole scores **one point** and brings the next mole out sooner; tapping an empty hole does
  nothing.
* When the countdown finishes the player is taken to the **Player** screen where the final score is
  shown. The player can enter a name and choose an avatar colour before submitting.
* Submitting stores the game on the **Leaderboard**, which keeps the best five scores of the session
  in descending order.

## Screens

| Activity | Purpose |
|---|---|
| `MainActivity` | Banner with **Play Game** and **Leaderboard** buttons |
| `GameActivity` | Timer, score and the 3x3 board; runs one 30 second game |
| `PlayerActivity` | Shows the final score, collects the player name and avatar |
| `LeaderboardActivity` | Top five scores with avatar, name and score |

Activity flow follows the UML state diagram in the specification. `GameActivity` and
`PlayerActivity` are declared with `android:noHistory="true"`, so pressing back always returns to
`MainActivity` and a finished game cannot be replayed by pressing back.

## Classes

| Class | Responsibility |
|---|---|
| `Mole` | One hole on the board: its index, its `ImageView` and whether a mole is showing |
| `Player` | Immutable name, avatar and score of one finished game |
| `Leaderboard` | Singleton that keeps the five best `Player` records, sorted best first |
| `GameLogic` | Game rules: mole loop (`Handler`), countdown (`CountDownTimer`), scoring and end of game |
| `MainActivity`, `GameActivity`, `PlayerActivity`, `LeaderboardActivity` | Activities from Part A |

`GameLogic` also exposes two small helpers that the UML class diagram does not show because it only
lists the core API: `whackMole(int)` (called when a hole is tapped, which is needed to award a point)
and `stopGame()` (called from `onDestroy` so no handler or timer outlives the screen).

## Layouts

Each layout matches the corresponding XML layout diagram in Appendix A: a vertical `LinearLayout`
root with `match_parent` size and a white background, weighted sections, and the `ConstraintLayout`
wrappers that centre the buttons. Colours, dimensions and `textAppearance` values follow the
diagrams, and the purple accent colour is `#6750A4` as given in Appendix E.

## Building and running

Requirements: Android Studio (or the Android SDK plus JDK 17+) and an emulator or device running
API 26 or newer.

```bash
git clone https://github.com/LittleFish-ui/20243007010-AssignmentTwo.git
cd 20243007010-AssignmentTwo
./gradlew assembleDebug          # build
./gradlew installDebug           # install on a running emulator/device
```

`local.properties` (which contains the path to your local Android SDK) is intentionally not
committed; Android Studio generates it when the project is opened.

## Project structure

```
app/src/main/java/nz/ac/waikato/whackamole/
    MainActivity.java
    GameActivity.java
    PlayerActivity.java
    LeaderboardActivity.java
    GameLogic.java
    Mole.java
    Player.java
    Leaderboard.java
app/src/main/res/
    layout/     activity_main.xml, activity_game.xml, activity_player.xml, activity_leaderboard.xml
    drawable/   supplied mole, hole and banner artwork
    values/     strings.xml, colors.xml, themes.xml
```
