#!/usr/bin/env python3
from zeep import Client

WSDL_URL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso?WSDL"

def number_to_words(number: int) -> str:
    client = Client(wsdl=WSDL_URL)
    result = client.service.NumberToWords(ubiNum=number)
    return result

if __name__ == "__main__":
    try:
        num = int(input("Digite um número inteiro para converter em palavras: "))
        words = number_to_words(num)
        print(f"Resultado: {words}")
    except ValueError:
        print("Por favor, digite um número válido.")
