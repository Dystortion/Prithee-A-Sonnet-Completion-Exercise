Prithee - 1/21/26
Enoch Tan

Code Summary:
Main class is the program entry point
The program takes a pre-written sonnet and prints the sonnet word by word, stopping at a word and printing a set of underscores where the word should have been
The user will input a string that guesses the identity of the removed word
Every guess regardless of whether it is correct resets the game
Three correct guesses grants a win and ends the game, while three incorrect guesses ends the game on a loss.

Pseudocode:

let sonnetText = "Two households, both alike in dignity,.... our toil shall strive to mend. "

let numOfSuccesses = 0;
let numOfFailures = 0;
let sonnetArr = new ArrayList<String>();

for char in sonnetText
    currentWord = "";
    if char is not a letter or a "\'" or a "-"
        append the character to currentWord
    else
        if currentWord is not an empty string
            add the currentWord to the sonnet arraylist sonnetArr
            reset: currentWord = ""

return the sonnetArray

pick a random word:
    if the array is empty
    return null

else
    get a random integer using Random
    use the .get(int index) function on the arraylist sonnetArr
    return the String at that index

for char in sonnetText
    currentWord = ""
    if char is not a letter or a "\'" or a "-"
        append the character to currentWord
    else
        if the currentWord equals the randomly chosen word
            for i in range chosenWord.length()
                print "_"
            prompt the user for the next word
            read the input with scanner.next();
            if the userInput equals the chosenWord
                increment numOfSuccesses
                return a success message
                currentWord = ""
                exit the loop
            else
                increment numofFailures
                return a failure message
                currentWord = ""
                exit the loop
        else
            print the currentWord //essentially continue printing out the sonnet
            currentWord = ""
        print the current character (this case results when the character is not a letter or a character in a letter, nor the chosenWord, meaning it is punctuation or a space)

main:
    while numOfSuccesses < 3 && numofFailures < 3
        run the above loop
    if numOfSuccess == 3
        print out a success message
    else if numOfFailures == 3
        print out a failure message
    indicate to the player that the game is over

Tests:

1. "Two households both alike"
   should run normally with valid words, selecting a random word and prompting the user

2. ""
   should not run the game or prompt for input since the string is empty

3. "     "
   should not identify any words; whitespace alone should not start the game

4. ",.!?;:"
   should not identify any words; punctuation alone should not start the game

5. "-'-'-'"
   should not identify any words; hyphens and apostrophes alone do not count as words

7. "Hello, world! This-is a test."
   should parse words correctly, treating hyphenated words as a single word

8. "star-cross'd lovers"
   should handle words with apostrophes correctly and treat them as single words

9. "love love love love love"
   should stop only at the randomly selected occurrence of a repeated word

10. "Romeo romeo ROMEO"
    should be case-sensitive; words with different capitalization are treated separately

11. "Fair is foul and foul is fair"
    should stop at the correct randomly chosen occurrence of repeated words