public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Dala Echo", "folk", 2015);

        System.out.println("--- Normal ---");
        check("artist toString", artist.toString().equals("Dala Echo (folk, since 2015)"));
        Song a = new Song("A", artist, 185);
        check("185 seconds is 3:05", a.duration().equals("3:05"));
        a.play();
        a.play();
        a.like();
        check("1 like / 2 plays is 0.5", a.likeRate() == 0.5);

        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        Playlist list = new Playlist("Test", 3);
        list.add(a);
        list.add(b);
        list.add(c);
        check("total is 345 seconds", list.totalSeconds() == 345);
        check("moveUp swaps two songs", list.moveUp(1) && list.get(0) == b && list.get(1) == a);
        check("remove leaves no gap", list.remove(0) == b && list.getCount() == 2
                && list.get(0) == a && list.get(1) == c && list.get(2) == null);

        System.out.println("--- Boundary ---");
        check("years 1900 and 2026 are kept", new Artist("X", "pop", 1900).getDebutYear() == 1900
                && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("3600 seconds kept, 3601 unknown", new Song("X", artist, 3600).getSeconds() == 3600
                && new Song("X", artist, 3601).getSeconds() == 0);
        check("like without a play is false", !b.like() && b.getLikes() == 0);
        check("capacity 0 becomes 1, 101 becomes 100", new Playlist("X", 0).getCapacity() == 1
                && new Playlist("X", 101).getCapacity() == 100);
        Playlist small = new Playlist("Small", 1);
        small.add(b);
        check("add to a full playlist is false", !small.add(c) && small.getCount() == 1);
        Playlist tie = new Playlist("Tie", 2);
        tie.add(b);
        tie.add(c);
        check("mostPlayed returns the first on a tie", tie.mostPlayed() == b);

        System.out.println("--- Invalid ---");
        Artist bad = new Artist(null, " ", 1500);
        check("bad artist becomes unknown", bad.getName().equals("Unknown artist")
                && bad.getGenre().equals("other") && bad.getDebutYear() == 0);
        check("unknown year is never active", !bad.isActiveIn(2020));
        Song badSong = new Song("", null, -5);
        check("bad song becomes unknown", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.duration().equals("-:--"));
        check("add null or a duplicate is false", !list.add(null) && !list.add(a) && list.getCount() == 2);
        check("bad index is safe", list.get(-1) == null && list.remove(99) == null && !list.moveUp(0));

        System.out.println("--- Copy ---");
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && list.get(0) == a);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
