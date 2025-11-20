public final class emailfinal {
    private final String email;
    public emailfinal(String email) {
        int j=0;
        for(int i : email.toCharArray()) {
    
            if(i == '@') {
                j++;
            }
        }
        if(j != 1) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
        System.out.println("email bien etablie");
    }
}
