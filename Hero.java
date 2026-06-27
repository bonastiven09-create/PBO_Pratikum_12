public class Hero {
    public int id;       // Diubah jadi public
    public String nama;  // Diubah jadi public
    public int level;   // Diubah jadi public

    // Constructor Kosong
    public Hero() {}

    // Constructor Parameter
    public Hero(String nama, int level) {
        this.nama = nama;
        this.level = level;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getLevel() { return level; }
    public void setId(int id) { this.id = id; }
}