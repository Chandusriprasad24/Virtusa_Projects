import csv
import matplotlib.pyplot as plt
def monthly_summary(month):
    total=0
    try :
        with open("data.csv",mode="r") as file:
            reader= csv.reader(file)

            for row in reader:
                if not row or len(row)<3 :
                    continue
                date = row[0]
                if date.startswith(month):
                    total += float(row[2])
        print(f"\n Total expense for {month} : ₹ {total}")
    except FileNotFoundError:
        print("No data found")

def category_breakdown():
    category_totals = {}
    try :
        with open("data.csv",mode="r") as file:
            reader= csv.reader(file)

            for row in reader:
                if not row:
                    continue
                category=row[1]
                amount=float(row[2])
                if category in category_totals:
                    category_totals[category]+=amount
                else:
                    category_totals[category]=amount
        print("\nCategory Breakdown : ")
        for category,amount in category_totals.items():
            print(f"{category}: {amount:.2f}")
        return category_totals
    except FileNotFoundError:
        print("No data found")
        return {}

def highest_expense_category():
    data = category_breakdown()

    if data:
        highest = max(data, key=data.get)
        print(f"\nHighest Spending Category: {highest} (₹{data[highest]})")
    else:
        print("No data available")


def plot_monthly_pie(month):
    category_totals = {}

    try:
        with open("data.csv", mode="r") as file:
            reader = csv.reader(file)

            for row in reader:
                if not row or len(row) < 3:
                    continue

                date = row[0]

                if date.startswith(month):
                    category = row[1]
                    amount = float(row[2])

                    if category in category_totals:
                        category_totals[category] += amount
                    else:
                        category_totals[category] = amount

        if not category_totals:
            print("⚠️ No data for this month")
            return

        categories = list(category_totals.keys())
        amounts = list(category_totals.values())

        plt.figure()
        plt.pie(amounts, labels=categories, autopct='%1.1f%%')
        plt.title(f"Expense Distribution for {month}")
        plt.show()

    except FileNotFoundError:
        print("No data found")
def spending_insight():
    data = category_breakdown()

    if data:
        highest = max(data, key=data.get)
        print(f"\nInsight: You spend most on {highest}. Consider reducing it.")

def monthly_trend():
    import csv
    import matplotlib.pyplot as plt

    monthly_totals = {}

    try:
        with open("data.csv", mode="r") as file:
            reader = csv.reader(file)

            for row in reader:
                if not row or len(row) < 3:
                    continue

                date = row[0]
                month = date[:7]   # Extract YYYY-MM
                amount = float(row[2])

                if month in monthly_totals:
                    monthly_totals[month] += amount
                else:
                    monthly_totals[month] = amount

        if not monthly_totals:
            print("No data available")
            return

        # Sort months
        months = sorted(monthly_totals.keys())
        amounts = [monthly_totals[m] for m in months]

        plt.figure()
        plt.plot(months, amounts, marker='o')
        plt.title("Monthly Expense Trend")
        plt.xlabel("Month")
        plt.ylabel("Total Expense")
        plt.xticks(rotation=45)
        plt.tight_layout()
        plt.show()

    except FileNotFoundError:
        print("No data found")

def smart_insights():
    import csv

    monthly_totals = {}

    try:
        with open("data.csv", mode="r") as file:
            reader = csv.reader(file)

            for row in reader:
                if not row or len(row) < 3:
                    continue

                date = row[0]
                month = date[:7]
                amount = float(row[2])

                if month in monthly_totals:
                    monthly_totals[month] += amount
                else:
                    monthly_totals[month] = amount

        months = sorted(monthly_totals.keys())

        if len(months) < 2:
            print("Not enough data for insights")
            return

        last = monthly_totals[months[-1]]
        prev = monthly_totals[months[-2]]

        print("\nSmart Insight:")

        if last > prev:
            percent = ((last - prev) / prev) * 100
            print(f"Spending increased by {percent:.2f}% compared to last month")
        elif last < prev:
            percent = ((prev - last) / prev) * 100
            print(f"Spending decreased by {percent:.2f}% compared to last month")
        else:
            print("Spending remained the same")

    except FileNotFoundError:
        print("No data found")