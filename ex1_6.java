public class ex1_6 {
    public static void main(String[] args) {
        Employee Kimter = new Employee("Kimter", 20, 2404, "IT", "Developer");
        Car myCar = new Car("Mercedes-Benz", "C-Class", 2025, "Black", "123-4567");
        BankAccount myAccount = new BankAccount("Kimter", "ABA Bank", "123456789", 1000.0, "Checking");   
        video myVideo = new video("Frieren", "IDk", 2023, "Sci-Fi", "5 Stars");
    }

    static class Employee {
        String name;
        int age;
        int employeeID;
        String department;
        String position;
        public Employee(String name, int age, int employeeID, String department, String position) {
            this.name = name;
            this.age = age;
            this.employeeID = employeeID;
            this.department = department;
            this.position = position;
        }
    }

    static class Car {
        String Brand;
        String Model;
        int Year;
        String Color;
        String PlateNumber;
        public Car(String Brand, String Model, int Year, String Color, String PlateNumber) {
            this.Brand = Brand;
            this.Model = Model;
            this.Year = Year;
            this.Color = Color;
            this.PlateNumber = PlateNumber;
        }
    }

    static class BankAccount {
        String AccountHolderName;
        String BankName;
        String AccountNumber;
        double Balance;
        String AccountType;
        public BankAccount(String AccountHolderName, String BankName, String AccountNumber, double Balance, String AccountType) {
            this.AccountHolderName = AccountHolderName;
            this.BankName = BankName;
            this.AccountNumber = AccountNumber;
            this.Balance = Balance;
            this.AccountType = AccountType;
        }
    }

    static class video {
        String title;
        String director;
        int releaseYear;
        String genre;
        String rating;
        public video(String title, String director, int releaseYear, String genre, String rating) {
            this.title = title;
            this.director = director;
            this.releaseYear = releaseYear;
            this.genre = genre;
            this.rating = rating;
        }
    }
}
