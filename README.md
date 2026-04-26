**Project Overview**
This project was developed for a client, Artemis Financial, a company that develops personalized financial plans, including savings, retirement, investments, and insurance. The goal was to enhance the security of their public web application by implementing an additional layer of security in the form of a data verification mechanism. Specifically, the application required a checksum feature to ensure the integrity and authenticity of sensitive financial information.

**Security Implementation and Approach**
To address these requirements, I implemented HMAC-SHA256 to provide a secure checksum that verifies both data integrity and authenticity. I also configured HTTPS using a Java KeyStore to encrypt all client-server communication. One of my strengths during this project was being able to quickly identify where security controls were needed and applying industry-standard solutions rather than attempting a custom implementation. Secure coding is vital in financial applications because compromised data can lead to fraud and legal liability, which can weaken client trust. Strong security practices directly contribute to a company's long-term stability.

**Challenges and Learning**
The most challenging aspect of this project was learning how different layers of security work together. In particular, integrating the Java KeyStore involves generating a self-signed certificate and adding the correct information to the application configuration file. The vulnerability assessment process helped show where to focus future security improvements. There were some challenges in implementing the OWASP vulnerability check due to rate limiting by the NVD. However, these challenges were overcome by decreasing the default results per page in the pom.xml file. Dependency management is an important part of secure coding practices, and updating dependencies to remove vulnerabilities will be a keystone in all future projects.

**Security Enhancements and Testing**
Security was improved through multiple additional layers. These include HMAC-based verification, TLS encryption, and dependency vulnerability scanning using the OWASP Dependency-Check. After refactoring the code, I verified functionality by testing the application endpoint and confirming checksum generation.

**Tools and Practices**
This project utilized Java's built-in cryptographic libraries, Spring Boot for RESTful services, and OWASP Dependency-Check. I utilized several secure coding practices during this project, including proper exception handling and avoiding custom cryptographic implementations. These tools and practices are directly transferable to future development work.

**Portfolio Value**
This project demonstrates my ability to apply secure coding practices and integrate security into the development lifecycle. Additionally, this project highlights my understanding of DevSecOps practices, which will allow me to build secure, production-ready applications in the future. These skills are highly relevant in modern software engineering roles.
