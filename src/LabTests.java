public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        copyCases();

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }

    private static void normalCases() {
        System.out.println("--- Normal ---");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist toString with year", aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", aru, 185);
        Song b = new Song("B", aru, 60);
        Song c = new Song("C", aru, 30);
        check("duration of 185 s is 3:05", a.duration().equals("3:05"));

        a.play();
        a.play();
        a.like();
        check("likeRate is a double: 1 / 2 = 0.5", a.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 5);
        p.add(a);
        p.add(b);
        p.add(c);
        check("totalSeconds sums all songs", p.totalSeconds() == 275);
        check("mostPlayed finds the song", p.mostPlayed() == a);
        check("moveUp swaps two songs", p.moveUp(2) && p.get(1) == c && p.get(2) == b);
        check("remove returns the song and leaves no gap",
                p.remove(0) == a && p.getCount() == 2 && p.get(0) == c && p.get(1) == b
                        && p.get(2) == null);

        Playlist other = new Playlist("Other", 2);
        other.add(b);
        p.playAll();
        check("shared song has the same plays in both playlists",
                other.get(0).getPlays() == 1 && p.get(1).getPlays() == 1);
    }

    private static void boundaryCases() {
        System.out.println("--- Boundary ---");
        check("years 1900 and 2026 are kept",
                new Artist("X", "pop", 1900).getDebutYear() == 1900
                        && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("years 1899 and 2027 become 0",
                new Artist("X", "pop", 1899).getDebutYear() == 0
                        && new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("active in the debut year, not one year before",
                new Artist("X", "pop", 2018).isActiveIn(2018)
                        && !new Artist("X", "pop", 2018).isActiveIn(2017));
        check("lengths 1 and 3600 are kept, 3601 becomes 0",
                new Song("S", null, 1).getSeconds() == 1
                        && new Song("S", null, 3600).getSeconds() == 3600
                        && new Song("S", null, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("P", 0).getCapacity() == 1
                        && new Playlist("P", 101).getCapacity() == 100);

        Song first = new Song("First", null, 10);
        Song second = new Song("Second", null, 20);
        Playlist full = new Playlist("Full", 1);
        check("add to a full playlist is false", full.add(first) && !full.add(second));

        Playlist tie = new Playlist("Tie", 2);
        tie.add(first);
        tie.add(second);
        tie.playAll();
        check("mostPlayed returns the first song on a tie", tie.mostPlayed() == first);
        check("second like after one play is false",
                first.like() && !first.like() && first.getLikes() == 1);
    }

    private static void invalidCases() {
        System.out.println("--- Invalid ---");
        check("bad artist data becomes unknown",
                new Artist(null, " ", -1).toString().equals("Unknown artist (other)"));
        check("unknown debut year is never active", !new Artist("X", "pop", 0).isActiveIn(2020));

        Song bad = new Song(" ", null, -5);
        check("bad song data becomes unknown",
                bad.getTitle().equals("Untitled")
                        && bad.getArtist().getName().equals("Unknown artist")
                        && bad.duration().equals("-:--"));
        check("no plays: like is false, likeRate is 0.0", !bad.like() && bad.likeRate() == 0.0);

        Playlist p = new Playlist(null, 3);
        check("blank playlist name becomes New playlist", p.getName().equals("New playlist"));
        check("mostPlayed of an empty playlist is null", p.mostPlayed() == null);
        check("add null is false", !p.add(null) && p.getCount() == 0);
        check("adding the same object twice is false",
                p.add(bad) && !p.add(bad) && p.getCount() == 1);
        check("bad index: get and remove are null, moveUp is false",
                p.get(-1) == null && p.remove(1) == null && !p.moveUp(0) && !p.moveUp(1)
                        && p.getCount() == 1);
    }

    private static void copyCases() {
        System.out.println("--- Copy ---");
        Song s = new Song("S", null, 100);
        Playlist p = new Playlist("P", 5);
        p.add(s);
        Song[] copy = p.getSongs();
        check("getSongs has length count and the same objects", copy.length == 1 && copy[0] == s);
        copy[0] = null;
        check("changing the copy does not change the playlist", p.get(0) == s);
    }
}
