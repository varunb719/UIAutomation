import json
import pandas as pd

# Load JSON data from file
with open(r"D:\DMGQA\BATON_Family_Product\BATON\Automation\FrontendSuite\UI_Suite_REST_Added\AutomatedBatonSuite\id_priority.json", 'r', encoding='utf-8') as f:
    data = json.load(f)

# All possible priority labels:
priority_labels = ['0', '1', '2', '3']
priority_columns = ['P0', 'P1', 'P2', 'P3']

summary = []

for module, tcs in data.items():
    # Counter for each priority
    prio_counts = {v: 0 for v in priority_labels}
    for tc_id, prio in tcs.items():
        # Handle int or str priority from JSON
        p = str(prio).strip()
        if p in prio_counts:
            prio_counts[p] += 1
    row = {'Module': module}
    row.update({col: prio_counts[label] for col, label in zip(priority_columns, priority_labels)})
    row['Total'] = sum(prio_counts.values())
    summary.append(row)

# Build DataFrame
df = pd.DataFrame(summary)
df = df[['Module', 'P0', 'P1', 'P2', 'P3', 'Total']]
df.sort_values('Module', inplace=True)

# Save to Excel
df.to_excel('module_priority_summary.xlsx', index=False)
print("Summary written to module_priority_summary.xlsx")
