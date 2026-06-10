class functions{
    public static void main(String[] args){
        hello();
        greeting("john");
        int result = sum(5, 10);
        System.out.println("Sum: " + result);

        //login
        login("admin", "password");
    }

    public static void hello(){
        System.out.println("This is a function");
    }

    public static void greeting(String name){
        System.out.println("hello "+name);
    }

    public static int sum(int a, int b){
        return a+b;
    }

    public static void login(String username, String password){
       if(username.equals("admin") && password.equals("password")){
           System.out.println("Login successful");
       }
       else{
           System.out.println("Login failed");
       }
    }
    }

    class Abc{
        private int age;
        public void setAge(int age){
            this.age = age;
        }
        public int getAge(){
            return age;
        }
    }

    class Bank {
        private double balance;
        public void setBalance(double balance){
            this.balance = balance;
        }
        public double getBalance(){
            return balance;
        }
    }   