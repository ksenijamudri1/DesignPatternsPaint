# Design pattern demonstration - Simple Paint Application

You can draw points, lines, rectangles, circles, donuts and hexagons, pick their colors,
select and modify them, move them forward or backward on the canvas, and undo or redo
every action. A drawing can be saved as a whole, or as a log of commands that can be
loaded later and replayed all at once or one step at a time.

## Patterns used

- **MVC**: `DrawingModel` holds the shapes, `FrmDrawing` and `PnlDrawing` display them,
  and `DrawingController` handles what the user does.
- **Command**: every action (add, delete, modify, select, z-order changes) is a separate
  command, which is what makes undo and redo possible.
- **Prototype**: shapes can clone themselves, so a modify command keeps a copy of the
  shape as it was before the change.
- **Observer**: the frame listens to the controller and enables or disables buttons
  (Modify, Delete, Undo, Redo, z-order) depending on the current state.
- **Strategy**: saving and opening use either the command log or Java serialization.
- **Adapter**: `HexagonAdapter` wraps the hexagon class from `heksagon.jar` so it can be
  used like any other shape.

## Running

Import the `DizajnerskiObrasci` folder into Eclipse as an existing project and run
`application.Application`. Java 8 or newer is required. `heksagon.jar` is included in `lib/`.
