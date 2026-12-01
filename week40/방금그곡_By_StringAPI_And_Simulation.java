package week40;

public class 방금그곡_By_StringAPI_And_Simulation {
    public String solution(String m, String[] musicinfos) {

        String answer = "(None)";
        int curLength = 0;

        for(String musicInfo : musicinfos){

            StringBuilder sb = new StringBuilder();
            String[] mu = musicInfo.split(",");

            String start = mu[0];
            String[] s = start.split(":");

            int sh = Integer.parseInt(s[0]) * 60;
            int sm = Integer.parseInt(s[1]);

            String end = mu[1];
            String[] e = end.split(":");

            int eh = Integer.parseInt(e[0]) * 60;
            int em = Integer.parseInt(e[1]);

            int total = (eh + em) - (sh + sm);

            String music = mu[3];
            music = getConverted(music);

            int musicLength = music.length();

            int v1 = total / musicLength;
            int v2 = total % musicLength;

            String title = mu[2];

            for(int i = 0 ; i < v1 ; i++) sb.append(music);
            sb.append(music.substring(0, v2));

            int length = sb.toString().length();

            if(sb.toString().contains(getConverted(m)) && length > curLength){
                answer = title;
                curLength = length;
            }

        }

        return answer;
    }

    static String getConverted(String str){
        return str.replace("A#", "a")
                .replace("C#", "c")
                .replace("D#", "d")
                .replace("F#", "f")
                .replace("G#", "g")
                ;
    }
}
