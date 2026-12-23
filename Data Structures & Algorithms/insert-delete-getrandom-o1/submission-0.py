class RandomizedSet:

    #method: keep a list that keeps values to get random from
    # a hashmap that contains these valuess and v: index in list
    def __init__(self):
        self.hashmap = {}
        self.values = []

        

    def insert(self, val: int) -> bool:
        if val in self.hashmap:
            return False
        else:
            self.values.append(val)
            self.hashmap[val] = len(self.values) - 1
            return True
        
        

    def remove(self, val: int) -> bool:
        #remove item from values using hashmap index. values = [1,2, , 3,4]
        #move last to remoed index. update in hashmap
        if val in self.hashmap:
            index =  self.hashmap[val]
            self.values[index] = self.values[-1]
            self.hashmap[self.values[-1]] = index  # Update its new position

            self.values.pop()
            del self.hashmap[val]
            return True
        return False
        

    def getRandom(self) -> int:
        return random.choice(self.values)
        


# Your RandomizedSet object will be instantiated and called as such:
# obj = RandomizedSet()
# param_1 = obj.insert(val)
# param_2 = obj.remove(val)
# param_3 = obj.getRandom()