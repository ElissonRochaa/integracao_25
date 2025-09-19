import requests

URL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso"

# Cabeçalhos SOAP
headers = {
    "Content-Type": "text/xml; charset=utf-8",
    "SOAPAction": "NumberToDollars",
    "User-Agent": "Python-SOAP-Client"
}

# Envelope SOAP (XML)
body = """<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://www.dataaccess.com/webservicesserver/">
   <soapenv:Header/>
   <soapenv:Body>
      <web:NumberToDollars>
         <web:dNum>200</web:dNum>
      </web:NumberToDollars>
   </soapenv:Body>
</soapenv:Envelope>
"""

# Faz a requisição POST
response = requests.post(URL, data=body, headers=headers)

print("Status:", response.status_code)
print("Resposta XML:")
print(response.text)
