# QR Code Generator & Reader - Spring Boot Application

A modern web application built with Spring Boot that allows you to generate and read QR codes through a beautiful web interface.

## Features

- **QR Code Generation**: Generate QR codes from any text, URL, or data
- **QR Code Reading**: Upload and decode QR code images
- **Modern Web Interface**: Beautiful, responsive UI with Bootstrap 5
- **REST API**: Programmatic access to QR code operations
- **Drag & Drop**: Easy file upload with drag and drop support
- **Download & Copy**: Download generated QR codes or copy them to clipboard

## Technologies Used

- **Backend**: Spring Boot 3.2.0, Java 17
- **Frontend**: HTML5, CSS3, JavaScript, Bootstrap 5
- **QR Code Library**: Google ZXing
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### 1. Clone or Download the Project

Navigate to the project directory:
```bash
cd qr-springboot
```

### 2. Build the Application

```bash
mvn clean package
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/qr-springboot-0.0.1-SNAPSHOT.jar
```

### 4. Access the Application

Open your web browser and navigate to:
```
http://localhost:8080
```

## API Endpoints

### Generate QR Code (Download)
```
POST /generate
Content-Type: multipart/form-data

Parameters:
- text: The text to encode
- width: Image width (default: 300)
- height: Image height (default: 300)

Returns: PNG image file
```

### Generate QR Code (Base64)
```
POST /generate-base64
Content-Type: multipart/form-data

Parameters:
- text: The text to encode
- width: Image width (default: 300)
- height: Image height (default: 300)

Returns: JSON with base64 encoded image
```

### Read QR Code
```
POST /read
Content-Type: multipart/form-data

Parameters:
- file: Image file containing QR code

Returns: JSON with decoded text
```

### API Generate (Direct Image)
```
GET /api/generate?text=Hello&width=300&height=300

Returns: PNG image file
```

## Usage Examples

### Generate QR Code via cURL

```bash
# Generate QR code and save to file
curl -X POST -F "text=Hello World" -F "width=300" -F "height=300" \
  http://localhost:8080/generate -o qrcode.png

# Get base64 encoded QR code
curl -X POST -F "text=Hello World" -F "width=300" -F "height=300" \
  http://localhost:8080/generate-base64
```

### Read QR Code via cURL

```bash
curl -X POST -F "file=@qrcode.png" http://localhost:8080/read
```

## Configuration

The application can be configured through `application.properties`:

```properties
# Server port
server.port=8080

# File upload limits
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# QR code defaults
qr.code.default-width=300
qr.code.default-height=300
qr.code.error-correction-level=L
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/qrspringboot/
│   │       ├── QrSpringbootApplication.java
│   │       ├── controller/
│   │       │   └── QrCodeController.java
│   │       └── service/
│   │           └── QrCodeService.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           └── index.html
└── test/
    └── java/
        └── com/example/qrspringboot/
```

## Features in Detail

### QR Code Generation
- Supports any text input (URLs, plain text, JSON, etc.)
- Customizable dimensions (100px to 1000px)
- Error correction level: Low (L) for better readability
- Multiple output formats: PNG download, Base64 for web display

### QR Code Reading
- Supports common image formats (PNG, JPG, GIF, etc.)
- Drag and drop file upload
- Real-time validation and feedback
- Error handling for invalid or corrupted images

### Web Interface
- Responsive design that works on desktop and mobile
- Modern gradient design with Bootstrap 5
- Loading states and user feedback
- Copy to clipboard functionality
- Download generated QR codes

## Troubleshooting

### Common Issues

1. **Port already in use**: Change the port in `application.properties`
2. **File upload fails**: Check file size limits in configuration
3. **QR code not readable**: Ensure the image is clear and not corrupted

### Logs

Check the console output for detailed error messages. The application logs at INFO level by default.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open source and available under the MIT License.
