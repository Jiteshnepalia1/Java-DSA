public class Operators {
    static void main() {
        //Operators
        //it is a special symbols which peforms operations on values or variables
        //arithmeticOperators, relationalOperators, logicalOperator, assignmentOperator, unaryOperator, bitwiseOperator

        //Arithmetic Operator -> used to peform arithmetic operations
        int solveThisWeek = 25;
        int solveLastWeek = 15;

        //additionOperator (+)
        int total = solveThisWeek + solveLastWeek;
        System.out.println(total);

        //subtractionOperator (-)
        int difference = solveThisWeek - solveLastWeek;
        System.out.println(difference);

        //multiplicationOperator (*)
        int projected = solveThisWeek * 4;
        System.out.println(projected);

        //divisionOperator (/)
        int average = solveThisWeek / 7;
        System.out.println(average);

        //modulusOperator (%)
        int remainder = solveThisWeek % 7;
        System.out.println(remainder);

        //Relational Operator -> use for comparasion

        int currentStreak = 45;
        int targetStreak = 50;

        //equalToOperator (==)
        System.out.println(currentStreak == targetStreak);

        //notEqualTo (!=)
        System.out.println(currentStreak != targetStreak);

        //greaterThenOperator (>)
        System.out.println(currentStreak > targetStreak);

        //lessThenOperator (<)
        System.out.println(currentStreak < targetStreak);

        //greaterThenEqualTo (>=)
        System.out.println(currentStreak >= targetStreak);

        //lessThenEqualTo (<=)
        System.out.println(currentStreak <= targetStreak);

        //logicalOperators -> use to combine or modify conditions
        // it appy on 'T/F or conditions'
        //logicalAND, logicalOR, logicalNOT

        boolean completedDSA = true;
        boolean completedCore = false;

        //logicalAND (&&)
        System.out.println(completedDSA && completedCore);

        //logicalOR (||)
        System.out.println(completedDSA || completedCore);

        //logicalNOT (!)
        System.out.println(!completedCore);

        //assignmentOperator -> used to assign values to variables

        //assignmentOperator (=)
        int ratingPoints = 100;

        //addAssign (+=)
        ratingPoints += 20;
        System.out.println(ratingPoints);

        //subtractAssign (-=)
        ratingPoints -= 10;
        System.out.println(ratingPoints);

        //multiplyAssign (*=)
        ratingPoints *= 2;
        System.out.println(ratingPoints);

        //divideAssign (/=)
        ratingPoints /= 4;
        System.out.println(ratingPoints);

        //modulusassign (%=)
        ratingPoints %= 30;
        System.out.println(ratingPoints);

        // All the assignment operators except assign(=) is known as shortHand Notations.

        //unaryOperator
        //unaryPlus (+), unaryMinus(-), increament(++), decreament(--)

        int activeUsers = 100;

        int prefix = ++activeUsers;
        int postfix = activeUsers++;

        System.out.println(prefix);
        System.out.println(postfix);
        System.out.println(activeUsers);

    }
}