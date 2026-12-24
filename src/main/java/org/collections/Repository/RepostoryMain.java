package org.collections.Repository;

import org.collections.Iterable.MyCollection;

public class RepostoryMain {
    static void main(String[] args) {
        Repository<User, Long> users = new InMemoryRepository<>();

        User user1 = new User("Suraj", "suraj@gmail.com");
        User user2 = new User("Rahul", "rahul@gmail.com");

        users.save(user1, 101L);
        users.save(user2, 102L);
        System.out.println("Total UsersL " + users.count());

        // search
        System.out.println("Found:" + users.findById(101L).name());

        //Update
        users.save(new User("Suraj Kumar","suraj@mail.com"),101L);
        System.out.println("Updated: "
                + users.findById(101L).name());

        // Find all
        System.out.println("All users:");

        for (User user : users.findAll()) {
            System.out.println(user.name());
        }

        // Check existence
        System.out.println("Exists: "
                + users.existsById(102L));

        // Missing ID
        System.out.println("Missing: "
                + users.findById(999L));

        // Delete
        System.out.println("Deleted: "
                + users.deleteById(102L));

        System.out.println("Total users: " + users.count());

        // Verify independent collection
        MyCollection<User> copy = users.findAll();
        copy.clear();

        System.out.println("Repository size: "
                + users.count());

        // Test with another entity type
        Repository<Product, Integer> products =
                new InMemoryRepository<>();

        products.save(new Product("Laptop", 50000), 1);
        products.save(new Product("Keyboard", 1500), 2);

        System.out.println("All products:");

        for (Product product : products.findAll()) {
            System.out.println(product.name());
        }

        System.out.println("Total products: "
                + products.count());

        // Test logical equality
        Repository<User, String> stringIds =
                new InMemoryRepository<>();

        stringIds.save(
                new User("Aman", "aman@example.com"),
                new String("U101")
        );

        System.out.println("Logical equality: "
                + stringIds.existsById(new String("U101")));

        // Test null ID
        try {
            users.findById(null);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        // Test null entity
        try {
            users.save(null, 103L);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }


    }
}
