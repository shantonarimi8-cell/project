package Main;

// This class will hold all the necessary information for a single cake item.
public class CakePicture {
    private String name;
    private String flavor;
    private double price;
    private String imagePath; 

    // Constructor
    public CakePicture(String name, String flavor, double price, String imagePath) {
        this.name = name;
        this.flavor = flavor;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Getters - essential for displaying the data in the GUI
    public String getName() {
        return name;
    }

    public String getFlavor() {
        return flavor;
    }

    public double getPrice() {
        return price;
    }
    
    public String getImagePath() {
        // IMPORTANT: Ensure this path matches the location where you saved your images!
        // We assume images are placed inside a folder named 'images' within your project root.
        return imagePath; 
    }
}