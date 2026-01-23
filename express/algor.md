# Shipping Cost Calculator - Algorithm Documentation

## Flowchart

```mermaid
graph TB
    A[Start] --> B[Input: weight, destination, isExpress, isVip]
    B --> C{weight <= 0?}
    C -->|Yes| D[Throw Error: Invalid Weight]
    C -->|No| E{destination?}
    
    E -->|BANGKOK_METRO| F{Check Weight Range}
    E -->|PROVINCIAL| G{Check Weight Range}
    
    F -->|0-1 kg| F1[baseCost = 40]
    F -->|1-3 kg| F2[baseCost = 60]
    F -->|3-5 kg| F3[baseCost = 80]
    F -->|> 5 kg| F4[baseCost = 100]
    
    G -->|0-1 kg| G1[baseCost = 60]
    G -->|1-3 kg| G2[baseCost = 90]
    G -->|3-5 kg| G3[baseCost = 120]
    G -->|> 5 kg| G4[baseCost = 150]
    
    F1 --> H{isExpress?}
    F2 --> H
    F3 --> H
    F4 --> H
    G1 --> H
    G2 --> H
    G3 --> H
    G4 --> H
    
    H -->|Yes| I[expressFee = 30]
    H -->|No| J[expressFee = 0]
    
    I --> K[subtotal = baseCost + expressFee]
    J --> K
    
    K --> L{isVip?}
    L -->|Yes| M[discount = subtotal * 0.20]
    L -->|No| N[discount = 0]
    
    M --> O[totalCost = subtotal - discount]
    N --> O
    
    O --> P[Return: baseCost, expressFee, discount, totalCost]
    P --> Q[End]
```

## Pseudo Code

```
ALGORITHM ShippingCostCalculator

CONSTANTS:
    // Bangkok & Metropolitan Area Rates
    BANGKOK_RATE_0_1_KG = 40
    BANGKOK_RATE_1_3_KG = 60
    BANGKOK_RATE_3_5_KG = 80
    BANGKOK_RATE_OVER_5_KG = 100
    
    // Provincial Area Rates
    PROVINCIAL_RATE_0_1_KG = 60
    PROVINCIAL_RATE_1_3_KG = 90
    PROVINCIAL_RATE_3_5_KG = 120
    PROVINCIAL_RATE_OVER_5_KG = 150
    
    // Additional Fees
    EXPRESS_FEE = 30
    VIP_DISCOUNT_RATE = 0.20

FUNCTION calculateBaseCost(weight, destination)
    INPUT: weight (decimal), destination (BANGKOK_METRO or PROVINCIAL)
    OUTPUT: baseCost (decimal)
    
    IF weight <= 0 THEN
        THROW "Weight must be greater than 0"
    END IF
    
    IF destination = BANGKOK_METRO THEN
        RETURN calculateBangkokRate(weight)
    ELSE
        RETURN calculateProvincialRate(weight)
    END IF
END FUNCTION

FUNCTION calculateBangkokRate(weight)
    INPUT: weight (decimal)
    OUTPUT: rate (decimal)
    
    IF weight <= 1 THEN
        RETURN BANGKOK_RATE_0_1_KG
    ELSE IF weight <= 3 THEN
        RETURN BANGKOK_RATE_1_3_KG
    ELSE IF weight <= 5 THEN
        RETURN BANGKOK_RATE_3_5_KG
    ELSE
        RETURN BANGKOK_RATE_OVER_5_KG
    END IF
END FUNCTION

FUNCTION calculateProvincialRate(weight)
    INPUT: weight (decimal)
    OUTPUT: rate (decimal)
    
    IF weight <= 1 THEN
        RETURN PROVINCIAL_RATE_0_1_KG
    ELSE IF weight <= 3 THEN
        RETURN PROVINCIAL_RATE_1_3_KG
    ELSE IF weight <= 5 THEN
        RETURN PROVINCIAL_RATE_3_5_KG
    ELSE
        RETURN PROVINCIAL_RATE_OVER_5_KG
    END IF
END FUNCTION

FUNCTION calculateTotalCost(weight, destination, isExpress, isVip)
    INPUT: weight (decimal), destination (enum), isExpress (boolean), isVip (boolean)
    OUTPUT: ShippingResult (baseCost, expressFee, discount, totalCost)
    
    // Step 1: Calculate base cost
    baseCost = calculateBaseCost(weight, destination)
    
    // Step 2: Add express fee if selected
    IF isExpress = TRUE THEN
        expressFee = EXPRESS_FEE
    ELSE
        expressFee = 0
    END IF
    
    // Step 3: Calculate subtotal
    subtotal = baseCost + expressFee
    
    // Step 4: Apply VIP discount if applicable
    IF isVip = TRUE THEN
        discount = subtotal * VIP_DISCOUNT_RATE
    ELSE
        discount = 0
    END IF
    
    // Step 5: Calculate final total
    totalCost = subtotal - discount
    
    RETURN (baseCost, expressFee, discount, totalCost)
END FUNCTION

END ALGORITHM
```

## Pricing Table

| Weight Range | Bangkok & Metro (Baht) | Provincial (Baht) |
|--------------|------------------------|-------------------|
| 0 - 1 kg     | 40                     | 60                |
| > 1 - 3 kg   | 60                     | 90                |
| > 3 - 5 kg   | 80                     | 120               |
| > 5 kg       | 100                    | 150               |

**Additional Options:**
- Express Service: +30 Baht
- VIP Discount: 20% off total
