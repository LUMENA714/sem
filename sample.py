from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.chrome.service import Service
from webdriver_manager.chrome import ChromeDriverManager
import time

driver = webdriver.Chrome(service=Service(ChromeDriverManager().install()))
driver.maximize_window()

driver.get("file:///C:/Users/lumena.u/selenium/login.html")

# TC_001 - Valid Login
driver.find_element(By.ID, "email").send_keys("test@gmail.com")
driver.find_element(By.ID, "password").send_keys("Test@123")
driver.find_element(By.ID, "loginBtn").click()
time.sleep(1)

msg = driver.find_element(By.ID, "message").text
print("TC_001 Valid Login:", "PASS" if "Successful" in msg else "FAIL")

driver.find_element(By.ID, "email").clear()
driver.find_element(By.ID, "password").clear()

# TC_002 - Wrong Password
driver.find_element(By.ID, "email").send_keys("test@gmail.com")
driver.find_element(By.ID, "password").send_keys("wrong123")
driver.find_element(By.ID, "loginBtn").click()
time.sleep(1)

msg = driver.find_element(By.ID, "message").text
print("TC_002 Wrong Password:", "PASS" if "Invalid" in msg else "FAIL")

driver.find_element(By.ID, "email").clear()
driver.find_element(By.ID, "password").clear()

# TC_003 - Empty Fields
driver.find_element(By.ID, "loginBtn").click()
time.sleep(1)

msg = driver.find_element(By.ID, "message").text
print("TC_003 Empty Fields:", "PASS" if "empty" in msg.lower() else "FAIL")

driver.quit()