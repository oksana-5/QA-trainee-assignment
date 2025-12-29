package builders;

import lombok.Getter;

@Getter
public class AdBuilder {

    private int sellerId;
    private String name;
    private int price;
    private Statistics statistics;

    public static class Statistics {
        private int likes;
        private int viewCount;
        private int contacts;

        private Statistics(StatisticsBuilder builder) {
            this.likes = builder.likes;
            this.viewCount = builder.viewCount;
            this.contacts = builder.contacts;
        }

        public static class StatisticsBuilder {
            private int likes;
            private int viewCount;
            private int contacts;

            public StatisticsBuilder withLikes(int likes) {
                this.likes = likes;
                return this;
            }

            public StatisticsBuilder withViewCount(int viewCount) {
                this.viewCount = viewCount;
                return this;
            }

            public StatisticsBuilder withContacts(int contacts) {
                this.contacts = contacts;
                return this;
            }

            public Statistics build() {
                return new Statistics(this);
            }
        }
    }

    private AdBuilder(Builder builder) {
        this.sellerId = builder.sellerId;
        this.name = builder.name;
        this.price = builder.price;
        this.statistics = builder.statistics;
    }

    public static class Builder {
        private int sellerId;
        private String name;
        private int price;
        private Statistics statistics;

        public Builder withSellerId(int sellerId) {
            this.sellerId = sellerId;
            return this;
        }

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withPrice(int price) {
            this.price = price;
            return this;
        }

        public Builder withStatistics(Statistics statistics) {
            this.statistics = statistics;
            return this;
        }

        public AdBuilder build() {
            return new AdBuilder(this);
        }

    }

}