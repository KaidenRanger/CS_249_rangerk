package edu.rangerk.assign06;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import edu.rangerk.assign04.GameBoard;

public class GameState implements Loadable {

    private ArrayList<Loadable> objects = new ArrayList<>();
    private GameBoard baseMap = new GameBoard(12, 30, '.');

    public Loadable createLoadable(String typeName) throws GameFileException {
        switch (typeName) {
            case "Skeleton":
                return new Skeleton();
            case "Rat":
                return new Rat();
            case "Item":
                return new Item();
            case "Tome":
                return new Tome();
            default:
                throw new GameFileException("Unknown type: " + typeName);
        }
    }

    @Override
    public void load(Scanner input) throws GameFileException {
        objects.clear();
        baseMap.clearBoard('.');

        int lines = input.nextInt();

        for (int i = 0; i < lines; i++) {
            String typeName = input.next();
            Loadable m = createLoadable(typeName);

            // If m.load() throws a GameFileException,
            // it should bubble up and be printed by Oblivion unchanged.
            m.load(input);

            objects.add(m);

            if (m instanceof Drawable) {
                ((Drawable) m).draw(baseMap);
            }
        }
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("MAP:\n");
        sb.append(baseMap.getBoardString()).append("\n");

        sb.append("CREATURES:\n");
        for (Loadable obj : objects) {
            if (obj instanceof Creature) {
                sb.append("* ").append(obj.toString()).append("\n");
            }
        }

        sb.append("INVENTORY:\n");
        for (Loadable obj : objects) {
            if (obj instanceof Item) {
                sb.append("* ").append(obj.toString()).append("\n");
            }
        }

        return sb.toString();
    }

    public void save(String filename) throws GameFileException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.print(this.toString());
        } catch (Exception e) {
            throw new GameFileException("Failed to save file!", e);
        }
    }
}
