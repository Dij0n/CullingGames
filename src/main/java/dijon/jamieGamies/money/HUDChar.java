package dijon.jamieGamies.money;

public enum HUDChar {

    SPACE {
        public String toString() {
            return "                                                               ";
        }
    },
    NSPACE{
        public String toString() {
            return "\uDAFF\uDFFF";
        }
    },
    ONE {
        public String toString() {
            return "\uC001";
        }
    },
    TWO {
        public String toString() {
            return "\uC002";
        }
    },
    THREE {
        public String toString() {
            return "03";
        }
    },
    FOUR {
        public String toString() {
            return "\uC004";
        }
    },
    FIVE {
        public String toString() {
            return "\uC005";
        }
    },
    SIX {
        public String toString() {
            return "\uC006";
        }
    },
    SEVEN {
        public String toString() {
            return "\uC007";
        }
    },
    EIGHT {
        public String toString() {
            return "\uC008";
        }
    },
    NINE {
        public String toString() {
            return "\uC009";
        }
    },
    ZERO {
        public String toString() {
            return "\uC010";
        }
    },
    BG {
        public String toString() {
            return "\uC011";
        }
    },
    BGM {
        public String toString() {
            return "\uC01A";
        }
    },
    BGL {
        public String toString() {
            return "\uC01B";
        }
    },
    MONEY {
        public String toString() {
            return "\uC012";
        }
    },
    PERIOD {
        public String toString() {
            return "\uC013";
        }
    },
    M {
        public String toString() {
            return "\uC014";
        }
    },
    B {
        public String toString() {
            return "\uC015";
        }
    };

    public static String getNegatives(int s){
        String integer = String.valueOf(s);

        String repeat = String.valueOf(NSPACE).repeat(integer.length());

        return switch (integer.length()){
            case 1 -> repeat.repeat(32);
            case 2 -> repeat.repeat(18);
            case 3 -> repeat.repeat(13);
            case 4, 5 -> repeat.repeat(11);
            case 6 -> repeat.repeat(9) + String.valueOf(NSPACE).repeat(4);
            case 7 -> repeat.repeat(9);
            case 8 -> repeat.repeat(8);
            case 9 -> repeat.repeat(7);
            default -> repeat.repeat(6) + String.valueOf(NSPACE).repeat(4);
        };
    }

    public static String getBG(int s){
        String integer = String.valueOf(s);
        return switch (integer.length()){
            case 1, 2, 3, 4 -> BG.toString();
            case 5, 6 -> BGM.toString();
            default -> BGL.toString();
        };

    }

    public static String getCharByInt(int i){
        return switch (i){
            case 0 -> ZERO.toString();
            case 1 -> ONE.toString();
            case 2 -> TWO.toString();
            case 3 -> THREE.toString();
            case 4 -> FOUR.toString();
            case 5 -> FIVE.toString();
            case 6 -> SIX.toString();
            case 7 -> SEVEN.toString();
            case 8 -> EIGHT.toString();
            case 9 -> NINE.toString();
            default -> "";
        };
    }

    public static String getStringByInt(int i){
        String integer = String.valueOf(i);
        StringBuilder done = new StringBuilder();
        for(String c : integer.split("")){
            done.append(getCharByInt(Integer.parseInt(c)));
        }

        return reduce(done.toString());
    }

    public static String reduce(String string){
        if(string.length() <= 7) return string;

        if(string.length() == 8){
            return String.valueOf(string.charAt(0)) +
                    string.charAt(1) +
                    PERIOD +
                    string.charAt(2) +
                    string.charAt(3) +
                    string.charAt(4) +
                    M;
        }

        if(string.length() == 9){
            return String.valueOf(string.charAt(0)) +
                    string.charAt(1) +
                    string.charAt(2) +
                    PERIOD +
                    string.charAt(3) +
                    string.charAt(4) +
                    M;
        }

        if(string.length() == 10){
            return String.valueOf(string.charAt(0)) +
                    PERIOD +
                    string.charAt(1) +
                    string.charAt(2) +
                    string.charAt(3) +
                    string.charAt(4) +
                    B;
        }
        return string;
    }

}
