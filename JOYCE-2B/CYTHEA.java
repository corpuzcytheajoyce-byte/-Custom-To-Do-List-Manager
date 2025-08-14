/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cythea;

import java.util.Scanner;

public class CYTHEA {

    
    static class TaskNode {
        String title;
        TaskNode next;

        
        public TaskNode(String title) {
            this.title = title;
            this.next = null;
        }
    }

   
    static class ToDoList {
        TaskNode head;

       
        public ToDoList() {
            head = null;
        }

        public void addTask(String title) {
            TaskNode newTask = new TaskNode(title);
            if (head == null) {
                head = newTask;
            } else {
                TaskNode current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newTask;
            }
            System.out.println("Task added!");
        }

        
        public void deleteTask(String title) {
            if (head == null) {
                System.out.println("No tasks to delete.");
                return;
            }

            if (head.title.equals(title)) {
                head = head.next; // Removing the first task
                System.out.println("Task deleted!");
                return;
            }

            TaskNode current = head;
            while (current.next != null && !current.next.title.equals(title)) {
                current = current.next;
            }

            if (current.next == null) {
                System.out.println("Task not found!");
            } else {
                current.next = current.next.next; // Deleting the task
                System.out.println("Task deleted!");
            }
        }

        
        public void printTasks() {
            if (head == null) {
                System.out.println("No tasks to display.");
                return;
            }

            TaskNode current = head;
            System.out.println("Tasks in the list:");
            while (current != null) {
                System.out.println("- " + current.title);
                current = current.next;
            }
        }

        
        public boolean contains(String title) {
            TaskNode current = head;
            while (current != null) {
                if (current.title.equals(title)) {
                    return true;
                }
                current = current.next;
            }
            return false;
        }
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ToDoList todoList = new ToDoList();
        
        while (true) {
            
            System.out.println("\n1. Add task");
            System.out.println("2. Delete task");
            System.out.println("3. View all tasks");
            System.out.println("4. Search task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    // Add a task
                    System.out.print("Enter task title: ");
                    String titleToAdd = scanner.nextLine();
                    todoList.addTask(titleToAdd);
                    break;

                case 2:
                   
                    System.out.print("Enter task title to delete: ");
                    String titleToDelete = scanner.nextLine();
                    todoList.deleteTask(titleToDelete);
                    break;

                case 3:
                   
                    todoList.printTasks();
                    break;

                case 4:
                   
                    System.out.print("Enter task title to search: ");
                    String titleToSearch = scanner.nextLine();
                    if (todoList.contains(titleToSearch)) {
                        System.out.println("Task found!");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 5:
                 
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
