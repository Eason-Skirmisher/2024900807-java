Q1:
"=" checks if they are the same object. We use "new" twice, so a and b are different objects.
Our equals checks their email. They share the same email, so equals returns true.
Same data, but two separate objects.

Q2:
Email is unique. Many people can have the same name, but one email belongs to only one person.
Names can change or have different spellings. So we use email as customer’s ID.

Q3:
    @Override
    public boolean equals(Object obj) {
        if (this == obj)                        // same object: equal, stop here
            return true;
        if (obj == null)                        // compared with null: never equal
            return false;
        if (getClass() != obj.getClass())       // not a Customer: not equal
            return false;
        Customer other = (Customer) obj;        // it is a Customer: cast it to read its fields
        if (email == null) {
            if (other.email != null)            // my email is null: equal only if his is null too
                return false;
        } else if (!email.equals(other.email))  // compare the text of the emails
            return false;
        return true;                            // nothing was different: equal
    }

Q4:
Rule: If a.equals(b) is true, they must have the same hashCode.
HashSet first uses hashCode, then uses equals to check.
If we write equals but forget hashCode, two equal objects may go to different buckets.
HashSet will store both of them. That’s wrong. So we make them together.

Source: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#hashCode()