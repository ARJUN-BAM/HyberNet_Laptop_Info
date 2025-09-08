package com.example.laptop_database.dao.imp;

import com.example.laptop_database.dao.LaptopDao;
import com.example.laptop_database.entity.Laptop;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Scanner;

@Repository
public class LaptopDaoImp implements LaptopDao {
    EntityManager emLaptop;
    @Autowired
    public LaptopDaoImp(EntityManager emLaptop) {
        this.emLaptop = emLaptop;
    }
    private Scanner getScanner()
    {
        return new Scanner(System.in);
    }
    @Transactional
    @Override
    public void save() {
        System.out.println("Enter the details for the new Laptop : [brand,model,ram,storage]");
        System.out.println();
        System.out.print("Enter brand Name: ");
        String brand = getScanner().nextLine();
        System.out.print("Enter model Name: ");
        String model = getScanner().nextLine();

        System.out.print("Enter ram Size: ");
        int ram = getScanner().nextInt();

        System.out.print("Enter storage Size: ");
        int storage = getScanner().nextInt();

        emLaptop.persist(new Laptop(brand,model,ram,storage));
        System.out.println("Data Stored!!!");
    }
    @Override
    @Transactional
    public List<laptop> findCarByName(String name) {
        Query q = mgr.createQuery("SELECT c FROM laptop c WHERE c.name = :name");
        q.setParameter("name",name);

        List<laptop> car = q.getResultList();
        return car;

    }

    @Override
    public laptop findCarByModel(String model) {
        Query q = mgr.createQuery("select c from laptop c where c.model= :model");
        q.setParameter("model",model);

        List<laptop> result = q.getResultList();
        System.out.println(result);
        return result.isEmpty()?null:result.get(0);
    }

    @Override
    public laptop findCarByBrand(String brand) {
        Query q = mgr.createQuery("select c from laptop c where c.brand= :brand");
        q.setParameter("brand",brand);
        List<laptop> brandresult=q.getResultList();
        System.out.println(brandresult);
        return brandresult.isEmpty()?null:brandresult.get(0);
    }

    @Override
    public void displayAll() {
        Query q = mgr.createQuery("select c from laptop c");
        List<laptop> ls = q.getResultList();
        System.out.println(ls);
    }

    @Override
    @Transactional
    public void searchBy() {

        Scanner sc = new Scanner(System.in);
        System.out.println("1. Search By ID");
        System.out.println("2. Search By Name");
        System.out.println("3. Search By Model");
        System.out.println("4. Search By Brand");
        System.out.println("5. Display All Details");
        System.out.println("6. Exit");
        System.out.print("Enter your choice :");
        int ch=sc.nextInt();

        switch (ch)
        {
            case 1:
                System.out.print("Enter the ID : ");
                int id = sc.nextInt();
                laptop foundId=findCar(id);
                System.out.println(foundId);
                break;
            case 2:
                System.out.print("Enter the CarName : ");
                String cn = sc.next();
                List<laptop> foundCarName = findCarByName(cn);
                System.out.println(foundCarName);
                break;
            case 3 :
                System.out.print("Enter the Car Model : ");
                String cm=sc.next();
                laptop foundCarModel=findCarByModel(cm);
                System.out.println(foundCarModel);
                break;
            case 4:
                System.out.print("Enter the Car Brand : ");
                String bd = sc.next();
                laptop foundCarBrand=findCarByBrand(bd);
                System.out.println(foundCarBrand);
                break;
            case 5:
                displayAll();
                break;
            case 6:
                return;

            default:
                System.out.println("You have entered Invalid Input..!");
                break;

        }






    }

    @Override
    @Transactional
    public void updateCar(int id) {

        Scanner sc = new Scanner(System.in);
        laptop found =findCar(id);
        if(found!=null)
        {
            for(;;)
            {
                System.out.println("1. Update Brand");
                System.out.println("2. Update Model");
                System.out.println("3. Update Name");
                System.out.println("4. Update Price");
                System.out.println("5. Exit");
                System.out.print("Enter your choice :");
                int choice = sc.nextInt();

                switch(choice)
                {
                    case 1 :
                        System.out.println("Enter new brand : ");
                        found.setBrand(sc.next());
                        System.out.println("Brand updated Successfully..!");
                        break;
                    case 2 :
                        System.out.println("Enter new Model : ");
                        found.setModel(sc.next());
                        System.out.println("Model updated Successfully..!");
                        break;
                    case 3:
                        System.out.println("Enter new Name :");
                        found.setName(sc.next());
                        System.out.println("Name updated Successfully..!");
                        break;
                    case 4 :
                        System.out.println("Enter updating Price : ");
                        found.setPrice(sc.nextDouble());
                        System.out.println("Price updated Successfully..!");
                        break;
                    case 5 :
                        mgr.merge(found);
                        System.out.println("Car Details Updated Successfully..!");
                        return;
                    default:
                        System.out.println("Invalid Input..!");

                }

            }
        }
        else
        {
            System.out.println("Car Not found in Database..!");
        }

    }

    @Override
    @Transactional
    public void deleteCar(int id) {

        laptop del = findCar(id);
        if(del!=null)
        {
            System.out.println(del);
            mgr.remove(del);
            System.out.println("Car details Deleted Successfully..!");
        }
        else
        {
            System.out.println("Car details not found..!");
        }

    }

    @Override
    public void deleteAlllaptop() {


        Query q = mgr.createQuery("Delete from laptop");
        int deleteCount=q.executeUpdate();

        System.out.println(deleteCount+" record Deleted Successfully..!");
    }

    @Override
    @Transactional
    public void delete() {

        Scanner sc = new Scanner(System.in);
        System.out.println("1. Delete Single CAR.");
        System.out.println("2. Delete All laptop.");
        System.out.print("Enter Choice : ");
        int del=sc.nextInt();
        switch (del)
        {
            case 1:
                System.out.print("Enter CAR ID: ");
                int car_id=sc.nextInt();
                deleteCar(car_id);
                break;
            case 2:
                deleteAlllaptop();
                break;
            default:
                System.out.println("Enter Valid Input..!");
        }
    }
}
