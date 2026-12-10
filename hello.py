def add(a, b):
    return a + b


def divide(a, b):
    # bug volontaire : pas de vérification de b == 0
    return a / b


if __name__ == "__main__":
    print(add(2, 3))
    print(divide(10, 2))
print(divide(1, 0))
