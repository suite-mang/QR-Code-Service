# QR Code Service

A small REST API that generates QR codes, built with Java and Spring Boot. Send it some text or a link and it returns a QR code image.

This is my solution to the [QRCode Service](https://hyperskill.org/projects/385) project on Hyperskill.

## Features

- Turns any text into a QR code: links, phone numbers, email addresses, contact cards
- Image sizes from 150 to 350 pixels
- PNG, JPEG and GIF output
- Four error correction levels
- Clear JSON error messages for invalid input

## Built with

- Java
- Spring Boot 3
- [ZXing](https://github.com/zxing/zxing) 3.5.2 for QR code generation
- Gradle

## Getting started

You need a JDK, version 17 or newer. Gradle is downloaded automatically by the wrapper.

```bash
git clone https://github.com/suite-mang/QR-Code-Service.git
cd QR-Code-Service
./gradlew ":QRCode_Service-task:bootRun"
```

On Windows, use `.\gradlew.bat` instead of `./gradlew`.

The service starts at `http://localhost:8181`. To use another port, change `server.port` in `QRCode Service/task/src/resources/application.properties`.

## API

### `GET /api/health`

Returns `200 OK` when the service is running.

### `GET /api/qrcode`

Returns a QR code image.

| Parameter    | Required | Default | Allowed values              |
|--------------|----------|---------|-----------------------------|
| `contents`   | yes      | -       | any text that is not blank  |
| `size`       | no       | `250`   | `150` to `350` (pixels)     |
| `correction` | no       | `L`     | `L`, `M`, `Q`, `H`          |
| `type`       | no       | `png`   | `png`, `jpeg`, `gif`        |

A higher correction level keeps the code readable when more of it is damaged: about 7% for `L`, 15% for `M`, 25% for `Q` and 30% for `H`.

#### Example

```bash
curl -o qrcode.png "http://localhost:8181/api/qrcode?contents=https://hyperskill.org&size=300&correction=H"
```

You can also open the URL in a browser. Special characters in `contents`, such as spaces and `&`, must be URL-encoded.

#### Errors

Invalid values return `400 Bad Request` with a JSON body:

```json
{
  "error": "Image size must be between 150 and 350 pixels"
}
```

| Problem              | Message                                            |
|----------------------|----------------------------------------------------|
| Blank `contents`     | `Contents cannot be null or blank`                 |
| Invalid `size`       | `Image size must be between 150 and 350 pixels`    |
| Invalid `correction` | `Permitted error correction levels are L, M, Q, H` |
| Invalid `type`       | `Only png, jpeg and gif image types are supported` |

If several values are invalid, the first matching error in this table is returned.

## Project structure

```
QRCode Service/task/
├── src/qrcodeapi/
│   ├── Application.java         starts the application
│   ├── QRCodeController.java    handles requests and validates parameters
│   └── QRCodeService.java       generates the QR code image
├── src/resources/
│   └── application.properties
└── test/
    └── QRCodeApiTest.java       Hyperskill tests
```

## Running the tests

```bash
./gradlew ":QRCode_Service-task:test"
```
