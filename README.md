# MeuMix API

API desenvolvida para controle de **comissão de vendas** com base no **mix de combustível** (gasolina e etanol), utilizando **Java**, **AWS Lambda**, **Serverless Framework** e **DynamoDB**.

O objetivo do projeto é calcular automaticamente:

* Totais vendidos por tipo de combustível
* Percentual de mix (ex: gasolina aditivada vs comum)
* Comissão devida com base em regras de negócio

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
* **AWS Lambda**
* **Cognito**
* **Serverless Framework**
* **DynamoDB**
* **Maven**
* **API Gateway**

---

## 📁 Estrutura do Projeto

```text
.
├── src/main/java/org/summer
│   ├── handler        # Handlers Lambda (entrypoints)
│   ├── utils          # Cálculos de mix, comissão e utilidades
│   ├── enums          # Enumeração de tipos de combustível
│   └── ...
├── pom.xml            # Configuração do Maven
├── serverless.yml     # Infraestrutura Serverless
├── .gitignore
└── README.md
```

---

## ⚙️ Regras de Negócio

### 🔹 Mix de Combustível

* **Gasolina** = Gasolina Comum + Gasolina Aditivada
* **Etanol** = Etanol Comum + Etanol Aditivado

O mix é calculado com base no percentual de combustível aditivado:

```
(montante aditivado / total do combustível) * 100
```

---

### 🔹 Comissão – Gasolina Aditivada

| Mix (%)      | Comissão por Litro |
| ------------ | ------------------ |
| < 45%        | R$ 0,00            |
| 45% – 49,99% | R$ 0,04            |
| ≥ 50%        | R$ 0,05            |

---

### 🔹 Comissão – Etanol Aditivado

| Mix (%)      | Comissão por Litro |
| ------------ | ------------------ |
| < 37%        | R$ 0,00            |
| 37% – 44,99% | R$ 0,03            |
| 45% – 49,99% | R$ 0,04            |
| ≥ 50%        | R$ 0,05            |

---

## 🔐 Variáveis de Ambiente

As variáveis de ambiente **não devem ser versionadas**.

Exemplo de `.env` (criar localmente):

```env
USER_POOL_ID=us-east-1_abcDefGh
CLIENT_ID=1a2b3c4d5e6f7g8h
USER_POOL_ARN=arn:aws:cognito-idp:us-east-1:123456789...
DYNAMODB_TABLE_NAME=abc
```

---

## 🚀 Como Rodar Localmente

### 1️⃣ Instalar dependências

```bash
mvn clean install
```

### 2️⃣ Instalar Serverless Framework

```bash
npm install -g serverless
```

### 3️⃣ Configurar credenciais AWS

```bash
aws configure
```

### 4️⃣ Deploy

```bash
serverless deploy
```

---

## 📦 Exemplo de Payload (Cadastro de Venda)

```json
{
  "fuelTypeEnum": "COMMON_GASOLINE",
  "liters": "13000"
}
```

> ⚠️ Importante: **não use separador de milhar** (ex: `13.000`).

---

## 📤 Exemplo de Retorno da API

```json
{
    "commission": {
        "gasoline": 460.46,
        "ethanol": 0.00
    },
    "totals": {
        "POWER_GASOLINE": 11511.5,
        "POWER_ETHANOL": 3003,
        "COMMON_GASOLINE": 13013,
        "COMMON_ETHANOL": 7007
    },
    "mix": {
        "powerEthanol": 30.00,
        "powerGasoline": 46.94
    }
}
```

---

## 🧼 Boas Práticas Aplicadas

* Princípios **SOLID** (SRP bem definido)
* Cálculos financeiros com **BigDecimal**
* Infraestrutura como código
* Separação clara entre cálculo, orquestração e infraestrutura
* Autenticação e autorização via Cognito

---

## 📌 Próximos Passos (Ideias)

* Testes unitários
* DTOs ao invés de Map
* App mobile
* Controle de comissão para venda de produtos automotivos
* Técnicas de previsão
---

## 👤 Autor

Desenvolvido por **Gabriel Attuy** 🚀
