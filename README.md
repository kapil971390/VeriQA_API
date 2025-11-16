# 🚀 VeriQA API Testing Framework

<div align="center">

![VeriQA Logo](https://img.shields.io/badge/VeriQA-API%20Testing-blue?style=for-the-badge&logo=testing-library)

**A Comprehensive API Testing Framework for Professional Quality Assurance**

[![Java](https://img.shields.io/badge/Java-21%20LTS-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.java.net/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat-square&logo=apache-maven&logoColor=white)](https://maven.apache.org/)
[![REST Assured](https://img.shields.io/badge/REST%20Assured-5.3.2-25A162?style=flat-square&logo=postman&logoColor=white)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-DC382D?style=flat-square&logo=testing&logoColor=white)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.24.0-FF6B35?style=flat-square&logo=qameta&logoColor=white)](https://docs.qameta.io/allure/)

---

**Created by [Kapil Rathore](https://github.com/kapil971390) 🇮🇳**

*Professional QA Engineer & API Testing Specialist*

---

</div>

## 📋 Table of Contents

- [🎯 Project Overview](#-project-overview)
- [✨ Key Features](#-key-features)
- [🛠️ Tech Stack](#️-tech-stack)
- [🚀 Quick Start](#-quick-start)
- [📁 Project Structure](#-project-structure)
- [🧪 Test Execution](#-test-execution)
- [📊 Reporting](#-reporting)
- [🔧 Configuration](#-configuration)
- [📈 Advanced Features](#-advanced-features)
- [🤝 Contributing](#-contributing)
- [📄 License](#-license)

## 🎯 Project Overview

**VeriQA** is a cutting-edge API testing framework designed for enterprise-level quality assurance. This project demonstrates comprehensive API testing capabilities with multiple testing approaches, advanced reporting, and professional-grade automation.

### 🌟 Why VeriQA?

- **Professional Structure**: Enterprise-ready codebase with best practices
- **Multiple Testing Approaches**: Programmatic (REST Assured) + GUI (Postman)
- **Advanced Reporting**: Beautiful test reports with Allure integration
- **Data-Driven Testing**: JSON-based test data management
- **Parallel Execution**: Multi-threaded test execution for faster results
- **Client-Ready**: Perfect for demonstrations and presentations

## ✨ Key Features

### 🔍 **Comprehensive Testing**
- ✅ REST API validation with REST Assured
- ✅ JSON/XML response validation
- ✅ HTTP status code verification
- ✅ Response time performance testing
- ✅ Data integrity validation
- ✅ Error handling and edge cases

### 🛡️ **Advanced Validation**
- ✅ Email format validation
- ✅ Required field validation
- ✅ Pagination testing
- ✅ Boundary value testing
- ✅ Concurrent request handling

### 📊 **Professional Reporting**
- ✅ Allure test reports with screenshots
- ✅ Detailed execution logs
- ✅ Performance metrics
- ✅ Test trend analysis
- ✅ GitHub Pages integration ready

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 21 LTS | Core programming language |
| **Maven** | 3.x | Build automation & dependency management |
| **REST Assured** | 5.3.2 | API testing framework |
| **TestNG** | 7.8.0 | Test execution framework |
| **Allure** | 2.24.0 | Test reporting |
| **Jackson** | 2.15.2 | JSON processing |
| **SLF4J + Logback** | Latest | Logging framework |

## 🚀 Quick Start

### Prerequisites
- ☕ Java 21 LTS or higher
- 📦 Maven 3.6+ 
- 🌐 Internet connection for API calls

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kapil971390/VeriQA_API.git
cd VeriQA_API
```

2. **Install dependencies**
```bash
mvn clean install
```

3. **Run tests**
```bash
mvn test
```

4. **Generate Allure report**
```bash
mvn allure:report
mvn allure:serve
```

## 📁 Project Structure

```
VeriQA_API/
├── 📁 java-rest-assured/           # Main Java testing framework
│   ├── 📄 pom.xml                  # Maven dependencies
│   └── 📁 src/test/java/com/veriqa/tests/
│       ├── 🧪 JSONPlaceholderAPITests.java    # JSONPlaceholder API tests
│       ├── 🧪 ReqResAPITests.java             # ReqRes API tests  
│       ├── 🧪 HTTPBinAPITests.java            # HTTPBin API tests
│       ├── 🧪 AdvancedAPITests.java           # Advanced testing patterns
│       ├── 🔧 TestDataManager.java            # Test data utilities
│       └── 🛡️ ResponseValidator.java          # Response validation utilities
├── 📁 postman-collections/         # Postman collections & environments
├── 📁 test-data/                   # JSON test data files
├── 📁 reports/                     # Generated test reports
├── 📁 scripts/                     # Automation scripts
└── 📁 docs/                        # Project documentation
```

## 🧪 Test Execution

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=HTTPBinAPITests
```

### Run with Custom TestNG Suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Parallel Execution
```bash
mvn test -Dthreadcount=5 -Dparallel=methods
```

## 📊 Reporting

### Generate Allure Reports
```bash
# Generate report
mvn allure:report

# Serve report locally
mvn allure:serve

# Clean previous results
mvn allure:clean
```

### Sample Test Results

```
🧪 Test Execution Summary:
✅ HTTPBin API Tests: 10/10 PASSED
✅ Advanced API Tests: 8/8 PASSED  
✅ Response Validation: 15/15 PASSED
⚡ Total Execution Time: 12.5 seconds
📊 Success Rate: 100%
```

## 🔧 Configuration

### TestNG Configuration (`testng.xml`)
- **Parallel Execution**: 3 threads
- **Listeners**: Allure TestNG integration
- **Test Suites**: Organized by functionality

### Environment Configuration
- **Base URLs**: Configurable via properties
- **Timeouts**: Customizable response timeouts
- **Retries**: Automatic test retry on failure

### Test Data Management
- **JSON Files**: Structured test data in `/test-data/`
- **Data Providers**: Dynamic test data loading
- **Environment Specific**: Different data sets per environment

## 📈 Advanced Features

### 🔄 **Data-Driven Testing**
```java
@Test(dataProvider = "userTestData")
public void testCreateUserWithVariousData(User userData) {
    // Automated testing with multiple data sets
}
```

### ⚡ **Performance Testing**
```java
@Test
public void testResponseTimeValidation() {
    ResponseValidator.validateResponseTime(response, 2000); // Max 2 seconds
}
```

### 🛡️ **Advanced Validation**
```java
// Email format validation
ResponseValidator.validateEmailFormat(userEmail);

// Required fields validation  
ResponseValidator.validateRequiredFields(response, Arrays.asList("id", "name", "email"));
```

### 🔄 **Concurrent Testing**
```java
@Test(invocationCount = 5, threadPoolSize = 3)
public void testConcurrentRequests() {
    // Parallel request execution
}
```

## 🎯 API Testing Coverage

### Supported APIs
- **JSONPlaceholder** - Sample REST API for testing
- **ReqRes** - User management API simulation
- **HTTPBin** - HTTP testing service
- **Custom APIs** - Easy integration with any REST API

### Test Scenarios
- ✅ CRUD operations (GET, POST, PUT, DELETE)
- ✅ Authentication & Authorization
- ✅ Request/Response validation
- ✅ Error handling & edge cases
- ✅ Performance & load testing
- ✅ Data integrity validation

## 🚀 Demo & Presentation Ready

This framework is designed for **client demonstrations** and includes:

- 📊 **Professional Reports**: Beautiful Allure reports with charts
- 🎯 **Multiple Test Approaches**: Shows versatility in testing
- 📈 **Performance Metrics**: Response time and throughput analysis  
- 🔍 **Detailed Validation**: Comprehensive test coverage examples
- 📱 **Easy Execution**: One-command test execution

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

### Development Guidelines
1. Follow Java coding standards
2. Add appropriate test coverage
3. Update documentation
4. Follow commit message conventions

## 📞 Contact

**Kapil Rathore** 🇮🇳  
*Professional QA Engineer & API Testing Specialist*

- 📧 Email: [Contact via GitHub](https://github.com/kapil971390)
- 🐙 GitHub: [@kapil971390](https://github.com/kapil971390)
- 💼 LinkedIn: [Connect for professional discussions]

---

<div align="center">

**⭐ If you find this project helpful, please give it a star! ⭐**

Made with ❤️ in India 🇮🇳

![Footer](https://img.shields.io/badge/Built%20with-❤️%20%26%20☕-red?style=for-the-badge)

</div>
