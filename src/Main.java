public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist ushio = new Artist("kensuke ushio", "soundtrack", 2007);
        Artist hotFreaks = new Artist("Hot Freaks", "indie pop", 2011);
        Artist metric = new Artist("Metric", "indie rock", 1998);
        Artist waitress = new Artist("Waitress", "alternative", 0);
        Artist azali = new Artist("AZALI", "electronic", 0);

        Song pool = new Song("in the pool", ushio, 4 * 60 + 5);
        Song gettingOver = new Song("Getting Over You", hotFreaks, 3 * 60 + 3);
        Song cats = new Song("Here Come The Cats", waitress, 2 * 60 + 34);
        Song alive = new Song("Help I'm Alive", metric, 4 * 60 + 46);
        Song chaos = new Song("CHAOS CONSTRUCT", azali, 60 + 49);
        Song named = new Song("Bexultan", azali, 3 * 60 + 5);

        System.out.println(ushio);
        System.out.println(hotFreaks);
        System.out.println(metric);
        System.out.println(waitress);
        System.out.println(azali);
        System.out.println("Same artist object: " + (chaos.getArtist() == named.getArtist()));

        System.out.println("\n=== Invalid input ===");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println("\n=== Two playlists share one song ===");
        Playlist liked = new Playlist("Liked Songs", 5);
        Playlist loop = new Playlist("loop", 3);
        liked.add(gettingOver);
        liked.add(cats);
        liked.add(alive);
        liked.add(pool);
        loop.add(pool);
        loop.add(chaos);
        loop.add(named);
        System.out.println("Add the same song again: " + liked.add(pool));

        liked.playAll();
        liked.playAll();
        liked.playAll();
        loop.playAll();
        pool.like();
        pool.like();
        alive.like();
        named.like();
        liked.printReport();
        loop.printReport();
        System.out.println("Plays of the shared song: in Liked Songs " + liked.get(3).getPlays()
                + ", in loop " + loop.get(0).getPlays());
        System.out.println("Like rate of " + pool.getTitle() + ": " + pool.likeRate());

        System.out.println("\n=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + liked.mostPlayed().getTitle());
        System.out.println("moveUp(3): " + liked.moveUp(3));
        liked.printReport();
        System.out.println("remove(0): " + liked.remove(0).getTitle());
        liked.printReport();

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = liked.getSongs();
        copy[0] = null;
        System.out.println("After copy[0] = null, playlist still has: " + liked.get(0).getTitle());
    }
}
