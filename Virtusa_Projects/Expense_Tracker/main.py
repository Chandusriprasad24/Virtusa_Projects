from expense_manager import add_expense, view_expenses
from analytics import highest_expense_category, monthly_summary, category_breakdown, spending_insight, plot_monthly_pie, \
    monthly_trend, smart_insights

while True:
    print("\n ---------------- Smart Expense Tracker ---------------- ")
    print ("1 -Add Expense")
    print("2 - View Expense")
    print("3 - Monthly Summary")
    print("4 - Category Breakdown")
    print("5 - Highest Spending Category")
    print("6 - Show pie Chart for Monthly Summary")
    print("7 - Spending Insights")
    print("8 - Monthly Trend")
    print("9 - Smart Insights")
    print("10 - Exit ")

    try:
        choice = int(input("Enter your choice: "))
    except ValueError:
        print("Invalid Input. Please enter number")
        break
    if choice == 1:
        date = input("Enter your date (YYYY-MM-DD): ")
        category = input("Enter category (Food/Travel/Bills ..etc) :")
        try :
            amount =float(input("Enter amount : "))
        except ValueError:
            print("Invalid amount")
            break
        description = input("Enter description : ")

        add_expense(date,category,amount,description)
    elif choice == 2:
        view_expenses()
    elif choice == 3:
        month=input ("Enter your month(YYYY-MM): ")
        monthly_summary(month)
    elif choice == 4:
        category_breakdown()
    elif choice == 5:
        highest_expense_category()
    elif choice == 6:
        month = input("Enter your month(YYYY-MM): ")
        plot_monthly_pie(month)

    elif choice == 7:
        spending_insight()
    elif choice == 8:
        monthly_trend()
    elif choice == 9:
        smart_insights()
    elif choice == 10:
        print("Exiting ...Thank you for using Smart Expense Tracker")
        break
    else:
        print("Invalid choice .Please try again")



