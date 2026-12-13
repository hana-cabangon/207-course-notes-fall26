# Week 14 - Extra Notes & Gotchas

## 14.1. What is a regular expression?
- **Regex:** a sequence of characters that specifies a pattern in text.
- **Purpose:** a regex is kind of like a pattern-matching filter for strings, you give it a rule for what a valid or target
squence of characters looks like and the regex engine checks where that pattern appears.

## 14.2. Some Useful Regex Symbols with Examples
- `[0-9]` equivalent to `\d`
- `[a-zA-Z0-9]` means match ONE character from ANY of the ranges listed inside (an OR relationship across those ranges exist).
  - Any lowercase letter from `a` to `z`, OR 
  - Any uppercase letter from `A` to `Z`, OR 
  - Any digit from `0` to `9`.

## 14.3. Repeating Patterns with Quantifiers
- `*` = zero or more (`a*` --> empty string/`a`/`aa`/... --> **`*` APPLIES ONLY TO THE SINGLE CHARACTER IMMEDIATELY BEFORE IT (`a`)**)
- `+` = 1 or more (`ab+` --> `ab`/`abb`/`abbb`... --> **`+` APPLIES ONLY TO THE SINGLE CHARACTER IMMEDIATELY BEFORE IT (`b`)**)
- `?` = zero or one (`a?b` --> `ab` or `b` --> **`?` APPLIES ONLY TO THE SINGLE CHARACTER IMMEDIATELY BEFORE IT (`a`)**)
- `{x}` = x # copies (`[a]{3}` --> `aaa`)
- `{x,}` = x # or more copies (`[abc]{2,}` --> `aa`/`ab`/`cb`/`aabbcc`...)
- `{x,y}` = between x and y # copies (`[a]{2,4}` --> `aa`/`aaa`/`aaaa`)

## 14.3.1. Character Classes
- `.` = any character (except newline `\n`)
- `\d` = any digit `[0-9]`
- `\D` = any non-digit `[^0-9]`
- `\s` = a whitespace character (`\n` newline, `\t` tab, `" "` blank String, `\r` carriage return)
- `\S` = a non-whitespace character
- `\w` = a word character `[a-zA-Z-0-9]` + `_`
- `\W` = a non-word character

## 14.3.2. Groups and Matching Strings with Repeated Characters
- `(...)` = indicates a **group** --> `([0-9])`matches a single digit say `2` and saves it as Group 1
  - Each backreference is permanently linked to its corresponding group #.
  - `(([de])f)\2\1` --> `"dfddf"` OR `"efeef"` 
    - Group 1 = `(([de])f)` = `df` or `ef`
      - Backreference = `\1` (since Group 1)
    - Group 2 = `([de])` = `d` or `e`
      - Backreference = `\2` (since Group 2)

  - **Group ordering is based on the order of the opening parentheses `(` from left to right!**
- `\<number>` = indicates a **backreference** --> the group immediately before it must be repeated <number> times

## 14.4. Example: A Pattern for Java Instance Variable Names
**JAVA'S NAMING CONVENTION FOR VARIABLES = `^[a-z][a-zA-Z0-9]*$`**
- `^` = anchor, indicates the start of the string
- `$` = another anchor, indicates the end of the string

## 14.4.1. What if There Are No Anchors?
A string will match the regex without anchors, as long as any substring contained within it matches the full regex.
- `[abc]C[a-e][24680]*[A-Z]` --> string that satisfies the full regex: `cCc6C` + many other ones...
  - SOLUTION: `aBZJSM12cCc6Cadefb-092813` --> because part of it contains `cCc6C`

## 14.5. Special symbols
- `[^...]` = matches any character that's NOT in the square brackets
- `\.` = matches precisely a literal `.` character
  - Example: `[0-9]\.[0-9]` --> `"1.2"` or `"3.8"` ...

## 14.5.2. Logical operators
- `|` = "or"
- `&&` = **intersection**, a character must match both the set before and after `&&`
  - Example: `[a-t&&r-z]` --> only matches strings "r", "s", "t"

## 14.6. Regex in Java
- **Rule of Thumb:** Put the regex in a string and double the number of backreferences if any.
  - Example: `(Hello)\w.*(1)\2` --> would be typed as `"(Hello)\\w.*(1)\\2"` in Java
- `\"` = matches precisely a literal `"` character.

## Week 14 Exercises
**Special Characters**
- **Outside [...]** --> you must specify if you're referring to it as a **quantifier** (no backslashes `.`) OR if you're
referring to it as a **literal character** (backslash required `\.`)
- **Inside [...]** --> special characters lose their special meaning, they're just **literal characters** (`[.$%?]` -->
means pick one of `.`/`$`/`%`/`?`)

**Standard pattern for pulling every matching substring out of a larger `String` using `Pattern` and `Matcher`:**
```java
List<String> results = new ArrayList<>();
Matcher matcher = SOME_PATTERN.matcher(text);
while (matcher.find()) { // loop that keeps jumping to the next matching substring inside `text`
  results.add(matcher.group());
}
return results;

// NOTE! method 'matcher' has to be called on a `Pattern` instance and then method `find` must be called on a `Matcher` instance
```

**Object Types**
- **`Pattern`:** Holds the compiled regex pattern/rules (compiled once via `Pattern.compile(...)`).
```java
Pattern courseCodePattern = Pattern.compile("[A-Z]{3}\\d{3}");
```

- **`Matcher`:** Connects that compiled `Pattern` to the raw input `String` you pass into `.matcher(text)` and tracks the
scanning progress/matches across that text.
```java
String text = "Take CSC207 or ECO220";
Matcher matcher = courseCodePattern.matcher(text);
```



