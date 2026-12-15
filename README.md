# CustomerBalanceApp

An Android app that stores customers in Cloud Firestore, validates and totals their balances, and reads the device light sensor in real time. Built for the Mobile Apps II module (Assignment 3, Dorset College Dublin).

The app has three jobs: list and add customers, calculate the total balance of all customers, and capture light sensor readings to show their average.

## Technologies used

1. Kotlin
2. Jetpack Compose (screens and navigation by state)
3. Cloud Firestore (Firebase)
4. ViewModel with `mutableStateOf`
5. Android `SensorManager` (light sensor)
6. JUnit (balance validation tests)
7. Gradle

## What the app does

The app opens on a main menu with the title "Welcome to my app" and two buttons.

**View customers**

1. Lists the customers stored in the Firestore collection `customers`.
2. "Calculate total" adds up the balances of all customers in the database and shows the result.
3. "Add customer" opens the data entry form.

**New customer**

1. The form has Name, Location and Balance.
2. The balance must be numeric and greater than zero. Text, negative values, zero and an empty field are refused with an error message, and nothing is saved.
3. "Save" with valid data writes the customer to Firestore and returns to the list. The new ID is the highest existing ID plus one.
4. "Cancel" returns to the list without saving.

**Light sensor**

1. Shows the current light value in lux, updated live while the screen is open.
2. "Capture" stores the current value in a list.
3. The screen shows the captured values and their average. Capturing 100, 200 and 300 gives an average of 200.
4. The sensor listener is registered when the screen opens and cancelled when it closes.

## Assignment requirements and where they are implemented

| Requirement | Where |
|-------------|-------|
| Database | Firestore collection `customers`, accessed by `CustomerRepository.kt` |
| Data entry page | `CustomerEntryScreen.kt`, `CustomerEntryViewModel.kt` |
| Balance validation (positive, numeric) | `BalanceValidator.kt` |
| Total balance button | `CustomersScreen.kt`, `CustomerService.kt` |
| JUnit test for the validation | `BalanceValidatorTest.kt` |
| Real-time sensor reading | `LightSensorReader.kt`, `LightSensorService.kt` |
| Capture button and average | `LightSensorScreen.kt`, `LightSensorViewModel.kt`, `LightSensorService.kt` |

## Architecture

The code is split in three layers, each one a package. A layer only calls the layer below it.

| Layer | Package | Responsibility |
|-------|---------|----------------|
| Presentation | `presentation` | Screens, navigation and ViewModels |
| Business | `business` | Model, validation, total, count, next ID and average |
| Data | `data` | Firestore access and the light sensor |

Calculations (total, count, average) live in the business layer, never in a screen. Only `CustomerRepository` knows about Firestore.

## Project structure

```
MobileApps2-Assignment3/
├── README.md
└── CustomerBalanceApp/
    └── app/
        ├── google-services.json
        └── src/
            ├── main/java/com/diegoalves/customerbalanceapp/
            │   ├── MainActivity.kt
            │   ├── presentation/
            │   │   ├── AppScreen.kt
            │   │   ├── screens/
            │   │   │   ├── MainMenuScreen.kt
            │   │   │   ├── CustomersScreen.kt
            │   │   │   ├── CustomerEntryScreen.kt
            │   │   │   └── LightSensorScreen.kt
            │   │   └── viewmodel/
            │   │       ├── CustomersViewModel.kt
            │   │       ├── CustomerEntryViewModel.kt
            │   │       └── LightSensorViewModel.kt
            │   ├── business/
            │   │   ├── model/Customer.kt
            │   │   ├── service/
            │   │   │   ├── CustomerService.kt
            │   │   │   └── LightSensorService.kt
            │   │   └── validation/BalanceValidator.kt
            │   ├── data/
            │   │   ├── CustomerRepository.kt
            │   │   └── LightSensorReader.kt
            │   └── ui/theme/
            └── test/java/com/diegoalves/customerbalanceapp/business/validation/
                └── BalanceValidatorTest.kt
```

## How to run

Requirements: Android Studio, an Android emulator or a physical device, and an internet connection (Firestore).

1. Clone the repository and open the `CustomerBalanceApp` folder in Android Studio.
2. Check that the Firebase configuration file is at `CustomerBalanceApp/app/google-services.json`.
3. Let Gradle sync, choose an emulator or device and press Run.

From the terminal, inside `CustomerBalanceApp`:

```bash
./gradlew assembleDebug
```

### Running the tests

```bash
./gradlew testDebugUnitTest
```

`BalanceValidatorTest` has four tests: a valid decimal, zero, a negative number and text.

### Testing the light sensor in the emulator

Open the emulator's Extended controls, go to Virtual sensors, then Additional sensors, and move the light control. The value on the Light sensor screen changes with it. If the option does not appear, open the emulator in a separate window.

## Author

Diego Alves de Oliveira - ID: 78952

Mobile Apps II, Assignment 3