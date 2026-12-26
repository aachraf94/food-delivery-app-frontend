# food-delivery-app-frontend

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Android 10+](https://img.shields.io/badge/Android%2010+-3DDC84?logo=android&logoColor=white)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

UI and client-side logic for food delivery app using kotlin and jetpack compose

## Features

- Sign up, log in, forgotten password and password change
- Restaurant list and search, restaurant menu and reviews
- Favorites, cart and orders
- User profile

## Tech stack

- Kotlin, Jetpack Compose (Material 3) and Navigation Compose
- Retrofit and OkHttp for the REST API
- Coil for images, SharedPreferences for local storage

## Run the app

Open the project in Android Studio (compile SDK 35, Android 10 / API 29 minimum) and run the `app` configuration.
The API address is the `BASE_URL` constant in `data/api/RetrofitClient.kt`.

## Authors

[Aymen Makhloufi](https://github.com/AymenMakhloufi) (mobile application) and [Achraf Abdelkebir](https://github.com/aachraf94) (REST API).

## License

[MIT](LICENSE). To report a vulnerability, see [SECURITY.md](SECURITY.md).
