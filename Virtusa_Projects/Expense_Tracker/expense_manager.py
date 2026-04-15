import csv
def add_expense(date,category,amount,description):
    with open ("data.csv",mode="a",newline="") as file:
        writer = csv.writer(file)
        writer.writerow([date,category,amount,description])
    print("Expense added successfully")

def view_expenses():
    try :
        with open("data.csv",mode="r") as file:
            reader = csv.reader(file)
            print("\n All Expenses: \n")
            print("Date\t\tCategory\t\tAmount\t\tDescription")
            print("-"*50)

            for row in reader:
                print(f"{row[0]}\t\t{row[1]}\t\t{row[2]}\t\t{row[3]}")
    except FileNotFoundError:
        print("No data found. Please add expense first")
        

