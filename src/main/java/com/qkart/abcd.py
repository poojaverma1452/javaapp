class Name:
    def __init__(self, name):
        self.name = name

    def __str__(self):
        .return self.name
    
    def add_numbers(self, num1, num2):
        """Method to add two numbers"""
        result = num1 + num2
        print(f"Sum: {result}")
        return result