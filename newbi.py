class Employee:
    company_name = "NEWBIE"


    def __init__(self,name,degis,sal):
        self.name = name
        self.degis = degis
        self.sal = sal


    def welcome(self):
        print("Welcome To NEWBIE",self.name)

    def showDetails(self):
        print("Degisnation = ",self.degis)
        print("Salary = ",self.sal)

e1 = Employee("Alisha","Asst. Manager",45000)
e1.welcome()
e1.showDetails()

e2 = Employee("Karan","Manager",85000)
e2.welcome()
e2.showDetails()

e3 = Employee("Seona","Project Head",75000)
e3.welcome()
e3.showDetails()

e4 = Employee("Pratik","Marketing Head",85000)
e4.welcome()
e4.showDetails()

e5 = Employee("Aisha","Chief Executive",95000)
e5.welcome()
e5.showDetails()