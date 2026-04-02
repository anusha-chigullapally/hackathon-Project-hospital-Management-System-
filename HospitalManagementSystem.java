package hackathondsa;

import java.util.Scanner;

public class HospitalManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalSystem h = new HospitalSystem();
        
        Search search = new Search(h.HT);
        Sort sort = new Sort(h.HT);
        Files file = new Files(h.HT);

        
        file.load(h);
        System.out.println("=======================================================");
        System.out.println("       Hospital Patient Management System              ");
        System.out.println("=======================================================");

        int choice;

        do {
            System.out.println("\n 1. Add Patient \n 2. Display Records \n 3. Search Records \n 4. Sort Records \n 5. Process Next \n 6. Handle Priority \n 7. Undo Last Operation \n 8.Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    h.addPatient(name, age, disease);
                    break;

                case 2:
                    h.display();
                    break;

                case 3:
                    System.out.println("Enter method to search \n 1. Search by ID \n 2. Search by Name ");
                    int s = sc.nextInt();
                    	switch(s)
                        {
                        case 1: 
                        	System.out.print("Enter Patient ID: ");
                        	int id = sc.nextInt();
                            Patient p = search.searchByID(id);
                            if (p != null)
                            {
                            	p.display();
                            } 
                            else 
                            {
                            System.out.println("Patient Not found");
                            }
                            break;
                         case 2: 
                            System.out.print("Enter Patient Name: ");
                            String patientName = sc.next();                       
                            search.searchByName(patientName);
                            break;
                            default: System.out.println("Invalid option");
                        }
                    
                    break;

                case 4:
                    System.out.println("Enter method to sort \n 1. Sort by ID \n 2. Sort by Admission Time \n 3. Sort by Age \n ");
                    int so = sc.nextInt();
                    	 switch(so)
                         {
                         case 1: sort.sortByID();
                         break;
                         case 2: sort.sortByTime();
                         break;
                         case 3: sort.sortByAge();
                         break;
                         default: System.out.println("Invalid choice");
                         }
                    break;

                case 5:
                    h.processNext();
                    break;

                case 6:
                    h.handlePriority();
                    break;

                case 7:
                    h.undo();
                    break;

                case 8:
                    System.out.println("Exiting program");
                    break;
                default: System.out.println("Invalid choice");
                    
            }

        } while (choice != 8);
    }
}
