import React from 'react';
import { Card, Text, Button, Avatar } from 'react-native-paper';
import { Link } from "expo-router"; // Import Link component


const LeftContent = (props) => <Avatar.Icon {...props} icon="movie" />;

const MovieCard = ({ item }) => {

    return (
        <Card style={{ marginBottom: 16 }}>
            <Card.Title title={item.title} subtitle={`Directed by ${item.director}`} left={LeftContent} />
            <Card.Content>
                <Text variant="bodyMedium">
                    Release Date: {item.releaseDate}
                </Text>
                <Text variant="bodyMedium">
                    Duration: {item.durationInMinutes} minutes
                </Text>
            </Card.Content>
            <Card.Actions>
                <Button>
                    <Link href={`./${item.id}`} relativeToDirectory>
                        Open
                    </Link>
                </Button>

            </Card.Actions>
        </Card>
    );
};

export default MovieCard;