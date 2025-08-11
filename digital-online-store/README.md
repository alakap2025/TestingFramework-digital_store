# Digital online store Test Automation Framework

##Features
- UI & API Testing with Selenium and RestAssured
- GenAI-powered test generation and element identification
- MongoDB for test data and element storage
- ExtentReports for rich reporting
- Jenkins CI/CD Pipeline
- EKS container deployment

## Setup
1. Clone repo
2. Run 'docker-compose up' for MongoDB
3. Configure Jenkins job
4. Deploy to EKS using 'kubectl apply -f eks/deployment.yaml'

##Test Execution
- Grouped by '@Test(groups= {"ui"}'
- Data driven via '@DataProvider'
- 