import json
from openpyxl import Workbook
import os

# Example JSON data (replace this with your actual JSON load)
fp = open(os.path.join(r"D:\DMGQA\BATON_Family_Product\BATON\Automation\FrontendSuite\UI_Suite_REST_Added\AutomatedBatonSuite","id_priority.json"))
data = json.load(fp)

wb = Workbook()
default_sheet = wb.active
wb.remove(default_sheet)

for module, testcases in data.items():
    ws = wb.create_sheet(title=module)

    # Headers
    ws.cell(row=1, column=1, value="TestCase ID")
    ws.cell(row=1, column=2, value="Priority 0")
    ws.cell(row=1, column=2, value="Priority 1")
    ws.cell(row=1, column=3, value="Priority 2")
    ws.cell(row=1, column=4, value="Priority 3")

    max_tc_length = len("TestCase ID")
    # Initialize counters
    count_p0 = 0
    count_p1 = 0
    count_p2 = 0
    count_p3 = 0

    row = 2

    for tc_id, priority in testcases.items():
        try:
            ws.cell(row=row, column=1, value=tc_id)
            if len(tc_id) > max_tc_length:
                max_tc_length = len(tc_id)
            # Place priority in its respective column
            if int(priority) == 0:
                ws.cell(row=row, column=2, value="0")
                count_p0 += 1
            if int(priority) == 1:
                ws.cell(row=row, column=3, value="1")
                count_p1 += 1
            elif int(priority) == 2:
                ws.cell(row=row, column=4, value="2")
                count_p2 += 1
            elif int(priority) == 3:
                ws.cell(row=row, column=5, value="3")
                count_p3 += 1
            row += 1
        except:
            pass

    # Write counts at the bottom
    ws.cell(row=row, column=1, value="Count")
    ws.cell(row=row, column=2, value=count_p0)
    ws.cell(row=row, column=3, value=count_p1)
    ws.cell(row=row, column=4, value=count_p2)
    ws.cell(row=row, column=5, value=count_p3)
    
    # Set column width based on longest TestCase ID
    ws.column_dimensions['A'].width = max_tc_length + 2  # extra padding

# Save workbook
wb.save("testcases_priority_updated.xlsx")
print("Excel file created with priorities in separate columns and counts.")