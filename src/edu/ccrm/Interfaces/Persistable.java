// Persistable.java
package edu.ccrm.Interfaces;

public interface Persistable {
    void saveToFile(String filename);
    void loadFromFile(String filename);
}
