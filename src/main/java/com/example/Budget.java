package com.example;

public class Budget {
    // Monthly Budget
    private double budgetGoal;
    private double currentSpending;

    public Budget(double budgetGoal){
        this.budgetGoal = budgetGoal;
        this.currentSpending = 0;
    }
    
    public double getBudget() {return budgetGoal;}
    public double getCurrentSpending() {return currentSpending;}

    // Basically, since we don't have the code for showing information, we will keep it true/false
    // if it is false, we can let the user know they can't make the new budget (ex. if it is -1, we cant have that as a budget)
    public boolean changeBudget(double newBudget) {
        if (newBudget > 0) {
            this.budgetGoal = newBudget;
            return true;
        } else {
            return false;
        }
    }

    public void addExpense(double amount){
        if (amount >0){
            currentSpending += amount;
        }
    }

    public boolean isGoalCompleted(){
        return currentSpending <= budgetGoal;
    }

    public boolean checkBudgetProgress(double expenses) {
        if (expenses > this.budgetGoal) {
            return false;
        } else {
            return true;
        }
    }
}