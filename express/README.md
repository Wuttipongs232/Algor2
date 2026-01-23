# Shipping Cost Calculator System
# ระบบคำนวณค่าจัดส่งสินค้า

A Java application for calculating shipping costs based on weight, destination, express service, and VIP membership.

## Features

- Calculate shipping costs based on package weight
- Support two destination zones: Bangkok & Metropolitan Area and Provincial Areas
- Express service option (+30 Baht)
- VIP member discount (20% off)
- Interactive command-line interface (Thai/English bilingual)

## Pricing Structure

### Bangkok & Metropolitan Area (กรุงเทพฯ และปริมณฑล)

| Weight Range | Cost (Baht) |
|--------------|-------------|
| 0 - 1 kg     | 40          |
| > 1 - 3 kg   | 60          |
| > 3 - 5 kg   | 80          |
| > 5 kg       | 100         |

### Provincial Areas (ต่างจังหวัด)

| Weight Range | Cost (Baht) |
|--------------|-------------|
| 0 - 1 kg     | 60          |
| > 1 - 3 kg   | 90          |
| > 3 - 5 kg   | 120         |
| > 5 kg       | 150         |

### Additional Services

- **Express Service**: +30 Baht
- **VIP Discount**: 20% off total

## Project Structure

```
express/
├── ShippingCalculator.java   # Core calculation logic
├── ShippingApp.java          # Main application with UI
├── algor.md                  # Algorithm documentation (English)
├── algor-th.md               # Algorithm documentation (Thai)
└── README.md                 # This file
```

## Requirements

- Java JDK 8 or higher

## How to Compile

```bash
cd d:\project\express
javac -encoding UTF-8 ShippingCalculator.java ShippingApp.java
```

## How to Run

```bash
java ShippingApp
```

## Usage Example

```
╔════════════════════════════════════════════════════════╗
║      SHIPPING COST CALCULATOR / ระบบคำนวณค่าจัดส่ง      ║
╚════════════════════════════════════════════════════════╝

----------------------------------------
Enter package weight (kg) / กรอกน้ำหนักพัสดุ (กก.): 2.5

Select destination / เลือกปลายทาง:
  1. Bangkok & Metropolitan Area (กรุงเทพฯ และปริมณฑล)
  2. Provincial Area (ต่างจังหวัด)
Enter choice (1 or 2): 1

Express service (+30 Baht)? / บริการด่วน (+30 บาท)?
  1. Yes (ใช่)
  2. No (ไม่)
Enter choice (1 or 2): 1

Are you a VIP member (20% discount)? / เป็นสมาชิก VIP (ลด 20%)?
  1. Yes (ใช่)
  2. No (ไม่)
Enter choice (1 or 2): 1

========================================
           YOUR SHIPPING INFO           
========================================
Weight:       2.50 kg
Destination:  Bangkok & Metro (กรุงเทพฯ และปริมณฑล)
Express:      Yes (ใช่)
VIP Member:   Yes (ใช่)

========================================
         SHIPPING COST SUMMARY          
========================================
Base Shipping Cost:    60.00 Baht
Express Service Fee:   30.00 Baht
VIP Discount (20%):   -18.00 Baht
----------------------------------------
TOTAL COST:            72.00 Baht
========================================
```

## Documentation

- [Algorithm Documentation (English)](algor.md) - Flowchart and pseudocode in English
- [Algorithm Documentation (Thai)](algor-th.md) - Flowchart and pseudocode in Thai

## Class Overview

### ShippingCalculator

Core class containing calculation logic:

- `calculateBaseCost(weight, destination)` - Calculate base shipping cost
- `calculateTotalCost(weight, destination, isExpress, isVip)` - Calculate total with all options
- `ShippingResult` - Inner class for cost breakdown

### ShippingApp

Main application class with:

- Interactive menu system
- Input validation
- Bilingual display (Thai/English)
