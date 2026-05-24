class Employee:
    company_name = "NEWBIE"


    def __init__(self,name,degis,sal):
        self.name = name
        self.degis = degis
        self.sal = sal


    def welcome(self):
        print("Welcome To NEWBIE",self.name)

e1 = Employee("Alisha","Asst. Manager",45000)
e1.welcome()

e2 = Employee("Karan","Manager",85000)

e3 = Employee("Seona","Project Head",75000)

e4 = Employee("Pratik","Marketing Head",85000)
