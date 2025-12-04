package com.pluralsight.dao;

//because this is in a different package it has to be imported
import com.pluralsight.models.Product;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;

public class ProductDao {

    //we need a DAO so we know how to connect to the DB and get connections from the pool
    private DataSource dataSource;

    //constructor so when we create a dao, it has the datasource passed in so it knows how to connect to the DB
    public ProductDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    //this is the method that knows how to get all products from the DB
    public ArrayList<Product> getAllProducts(){

        //start the empty list
        ArrayList<Product> products = new ArrayList<Product>();

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        SELECT
                            ProductName,
                            UnitPrice,
                            UnitsInStock,
                            (UnitPrice * UnitsInStock) AS InventoryValue
                        FROM
                            Products
                        ORDER BY
                            ProductName
                        """
                );

        ){

            //get the result set and loop over it to create java objects and add them to the list
            try( ResultSet results = preparedStatement.executeQuery()){

                while(results.next()) {
                    //create the new product from the results returned form the DB
                    Product newProduct = new Product(
                            results.getString("ProductName"),
                            results.getDouble("UnitPrice"),
                            results.getInt("UnitsInStock")
                    );

                    //add the prodcut to the list
                    products.add(newProduct);
                }

            }catch(SQLException e){
                System.out.println("stuff hit the fan" + e);
            }



        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        //return the list
        return products;

    }

    //this is the method that knows how to get all products from the DB
    public Product getProductByID(int prodcutId){

        Product product = null;

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        SELECT
                            ProductName,
                            UnitPrice,
                            UnitsInStock,
                            (UnitPrice * UnitsInStock) AS InventoryValue
                        FROM
                            Products
                        WHERE
                            ProductID = ?
                        ORDER BY
                            ProductName
                        """
                );

        ){

            preparedStatement.setInt(1, prodcutId);

            //get the result set and loop over it to create java objects and add them to the list
            try( ResultSet results = preparedStatement.executeQuery()){

                while(results.next()) {
                    //create the new product from the results returned form the DB
                    product = new Product(
                            results.getString("ProductName"),
                            results.getDouble("UnitPrice"),
                            results.getInt("UnitsInStock")
                    );

                }

            }catch(SQLException e){
                System.out.println("stuff hit the fan" + e);
            }



        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        //return the product
        return product;

    }

    public int addProduct(Product product){

        int rows = 0;

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                       INSERT INTO Products (ProductName) VALUES (?);
                       """
                );

        ){

            preparedStatement.setString(1, product.getProductName());

            rows = preparedStatement.executeUpdate();


        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        return rows;

    }

    public int addProductAndDisplayKeys(Product product){

        int rows = 0;

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Products (ProductName) VALUES (?);", Statement.RETURN_GENERATED_KEYS

                );

        ){

            preparedStatement.setString(1, product.getProductName());

            rows = preparedStatement.executeUpdate();

            try (ResultSet keys = preparedStatement.getGeneratedKeys()){
                // Iterate through the primary keys that were generated
                while (keys.next()) {
                    System.out.printf("%d key was added\n",
                            keys.getLong(1));
                }

            }


        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        return rows;

    }

    public int updateProductName(String productName, int productID){

        int rows = 0;

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                       UPDATE Products SET ProductName = ? WHERE ProductID = ?;
                       """
                );

        ){

            preparedStatement.setString(1, productName);
            preparedStatement.setInt(2, productID);

            rows = preparedStatement.executeUpdate();


        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        return rows;

    }

    public int deleteProduct(int productID){

        int rows = 0;

        //we got to try to run a query and get the results with a prepared statement
        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                       DELETE FROM Products WHERE ProductID = ?;
                       """
                );

        ){

            preparedStatement.setInt(1, productID);

            rows = preparedStatement.executeUpdate();


        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

        return rows;

    }

}
